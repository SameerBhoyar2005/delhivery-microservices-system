from fastapi import FastAPI, UploadFile, File, Form
from Ocrverification import verify
app = FastAPI()


@app.post("/verifydocumnets")
async def vrifydocumet(email: str = Form(...),
    pannumber: str = Form(...),
    rcnumber: str = Form(...), panimage : UploadFile = File(...),rcimage : UploadFile = File(...)):
    result = await verify(email,pannumber, panimage, rcnumber, rcimage)
    return result