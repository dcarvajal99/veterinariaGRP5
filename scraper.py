import urllib.request
import re

url = "https://www.alivetfarma.cl/servicios/"
req = urllib.request.Request(url, headers={'User-Agent': 'Mozilla/5.0'})
try:
    html = urllib.request.urlopen(req).read().decode('utf-8')
    img_urls = re.findall(r'<img[^>]+src="([^">]+)"', html)
    for img in img_urls:
        if img.endswith('.jpg') or img.endswith('.png'):
            print(img)
except Exception as e:
    print("Error:", e)
