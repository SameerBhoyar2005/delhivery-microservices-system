import pytesseract
import cv2
import re
import numpy as np
from fastapi import File
import logger
import logging

pytesseract.pytesseract.tesseract_cmd = r'C:\\Program Files\\Tesseract-OCR\\tesseract.exe'

async  def verify(email : str, pannumber : str, panimage : File, rcnumber : str , rcimage : File):
    logging.info("initiating verification for " + email)
    pan_image = await panimage.read()
    rc_image = await rcimage.read()

    nparr_pan = np.frombuffer(pan_image, np.uint8)
    pan_img = cv2.imdecode(nparr_pan, cv2.IMREAD_COLOR)

    nparr_rc = np.frombuffer(rc_image, np.uint8)
    rc_img = cv2.imdecode(nparr_rc, cv2.IMREAD_COLOR)

    pan_text = pytesseract.image_to_string(pan_img)
    rc_text = pytesseract.image_to_string(rc_img)

    # pan_number_extracted = re.search(r"\d{4}\s?\d{4}\s?\d{4}", pan_text)
    # rc_number_extracted = re.search(r"\d{4}\s?\d{4}\s?\d{4}", rc_text)
    #
    # is_pan_verified = pan_number_extracted and pan_number_extracted.group() == pannumber
    # is_rc_verified = rc_number_extracted and rc_number_extracted.group() == rcnumber

    pan_pattern = r"\b[A-Z]{5}[0-9]{4}[A-Z]\b"
    vehicle_pattern = r"\b[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}\b"

    pan_text = pan_text.upper()
    rc_text = rc_text.upper()

    pan_matches = re.findall(pan_pattern, pan_text)
    vehicle_matches = re.findall(vehicle_pattern, rc_text)

    if not re.fullmatch(pan_pattern, pannumber.upper()):
        logging.info("Invalid pan format from " + email)
        return {"status": "invalid_pan_format"}

    if not re.fullmatch(vehicle_pattern, rcnumber.upper()):
        logging.info("Invalid rc format from " + email)
        return {"status": "invalid_vehicle_number_format"}

    is_pan_verified = pannumber.upper() in pan_matches
    is_rc_verified = rcnumber.upper() in vehicle_matches

    if is_pan_verified and is_rc_verified:
        logging.info("all documents are verified of " + email)
        return {"status": "verified"}
    else:
        logging.info("all documents are not verified of " + email)
        return {"status": "unverified"}