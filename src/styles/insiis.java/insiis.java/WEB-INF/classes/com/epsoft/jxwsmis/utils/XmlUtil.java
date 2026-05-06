/*     */ package WEB.com.epsoft.jxwsmis.utils;
/*     */ 
/*     */ import com.epsoft.jxwsmis.entity.BodyInfoDTO;
/*     */ import com.epsoft.jxwsmis.entity.HeadInfoDTO;
/*     */ import com.epsoft.jxwsmis.entity.TradeInfoRootDTO;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import java.io.File;
/*     */ import java.util.List;
/*     */ import org.dom4j.Document;
/*     */ import org.dom4j.DocumentException;
/*     */ import org.dom4j.DocumentHelper;
/*     */ import org.dom4j.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XmlUtil
/*     */ {
/*     */   public static final String JHCARD_FILE_BASE_PATH = "JHCARD_WEBSERVICE";
/*     */   
/*     */   public static String getBasePath() {
/*  37 */     String path = "";
/*  38 */     if (System.getProperty("os.name").toUpperCase().indexOf("WINDOWS") != -1) {
/*     */ 
/*     */       
/*  41 */       File fdir = new File(File.separator);
/*  42 */       File f = new File(fdir, "JHCARD_WEBSERVICE");
/*  43 */       if (!f.exists()) {
/*  44 */         f.mkdir();
/*     */       }
/*  46 */       path = String.valueOf(File.separator) + "JHCARD_WEBSERVICE" + 
/*  47 */         File.separator;
/*     */     }
/*     */     else {
/*     */       
/*  51 */       File f = new File(String.valueOf(com.epsoft.jxwsmis.utils.XmlUtil.class.getResource("/").getPath()) + "/" + 
/*  52 */           "JHCARD_WEBSERVICE");
/*  53 */       if (!f.exists()) {
/*  54 */         f.mkdir();
/*     */       }
/*  56 */       path = String.valueOf(com.epsoft.jxwsmis.utils.XmlUtil.class.getResource("/").getPath()) + "/" + 
/*  57 */         "JHCARD_WEBSERVICE" + "/";
/*     */     } 
/*  59 */     return path;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TradeInfoRootDTO readSendXml(String sendinfo) throws AppException {
/*     */     try {
/*  67 */       Document document = DocumentHelper.parseText(sendinfo);
/*  68 */       Element root = document.getRootElement();
/*     */       
/*  70 */       TradeInfoRootDTO rootdto = new TradeInfoRootDTO();
/*     */ 
/*     */       
/*  73 */       Element headInfo = root.element("HEADINFO");
/*  74 */       HeadInfoDTO head = rootdto.getHEADINFO();
/*  75 */       List<Element> headList = headInfo.elements();
/*  76 */       for (int i = 0; i < headList.size(); i++) {
/*  77 */         Element e = headList.get(i);
/*  78 */         if (e.getName().equals("TRADECODE")) {
/*  79 */           head.setTRADECODE((e.getData() == null) ? "" : 
/*  80 */               e.getData().toString());
/*  81 */         } else if (e.getName().equals("RETCODE")) {
/*  82 */           head.setRETCODE((e.getData() == null) ? "" : 
/*  83 */               e.getData().toString());
/*  84 */         } else if (e.getName().equals("RETMSG")) {
/*  85 */           head.setRETMSG((e.getData() == null) ? "" : 
/*  86 */               e.getData().toString());
/*  87 */         } else if (e.getName().equals("TRADENO")) {
/*  88 */           head.setTRADENO((e.getData() == null) ? "" : 
/*  89 */               e.getData().toString());
/*  90 */         } else if (e.getName().equals("SENDSYSID")) {
/*  91 */           head.setSENDSYSID((e.getData() == null) ? "" : 
/*  92 */               e.getData().toString());
/*  93 */         } else if (e.getName().equals("RECEIVESYSID")) {
/*  94 */           head.setRECEIVESYSID((e.getData() == null) ? "" : 
/*  95 */               e.getData().toString());
/*  96 */         } else if (e.getName().equals("ISFILE")) {
/*  97 */           head.setISFILE((e.getData() == null) ? "" : 
/*  98 */               e.getData().toString());
/*  99 */         } else if (e.getName().equals("FILENAME")) {
/* 100 */           head.setFILENAME((e.getData() == null) ? "" : 
/* 101 */               e.getData().toString());
/* 102 */         } else if (e.getName().equals("PCH")) {
/* 103 */           head.setPCH((e.getData() == null) ? "" : 
/* 104 */               e.getData().toString());
/* 105 */         } else if (e.getName().equals("COUNTNUM")) {
/* 106 */           head.setCOUNTNUM((e.getData() == null) ? "" : 
/* 107 */               e.getData().toString());
/* 108 */         } else if (e.getName().equals("THISID")) {
/* 109 */           head.setTHISID((e.getData() == null) ? "" : 
/* 110 */               e.getData().toString());
/* 111 */         } else if (e.getName().equals("THISNUM")) {
/* 112 */           head.setTHISNUM((e.getData() == null) ? "" : 
/* 113 */               e.getData().toString());
/* 114 */         } else if (e.getName().equals("ISEND")) {
/* 115 */           head.setISEND((e.getData() == null) ? "" : 
/* 116 */               e.getData().toString());
/* 117 */         } else if (e.getName().equals("OPERATOR")) {
/* 118 */           head.setOPERATOR((e.getData() == null) ? "" : 
/* 119 */               e.getData().toString());
/* 120 */         } else if (e.getName().equals("PARAM1")) {
/* 121 */           head.setPARAM1((e.getData() == null) ? "" : 
/* 122 */               e.getData().toString());
/* 123 */         } else if (e.getName().equals("PARAM2")) {
/* 124 */           head.setPARAM2((e.getData() == null) ? "" : 
/* 125 */               e.getData().toString());
/* 126 */         } else if (e.getName().equals("PARAM3")) {
/* 127 */           head.setPARAM3((e.getData() == null) ? "" : 
/* 128 */               e.getData().toString());
/* 129 */         } else if (e.getName().equals("PARAM4")) {
/* 130 */           head.setPARAM4((e.getData() == null) ? "" : 
/* 131 */               e.getData().toString());
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 136 */       Element bodyinfo = root.element("BODYINFO");
/* 137 */       BodyInfoDTO body = rootdto.getBODYINFO();
/* 138 */       body.setBodyinfostr(bodyinfo.asXML());
/*     */       
/* 140 */       return rootdto;
/* 141 */     } catch (DocumentException e) {
/* 142 */       throw new AppException("瑙ｆ瀽浼犲叆鎶ユ枃鍙戠敓寮傚父" + e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getReturnXml(TradeInfoRootDTO tradedto) {
/* 151 */     return "<?xml version=\"1.0\" encoding=\"UTF-8\"?><ROOT><HEADINFO>" + 
/* 152 */       tradedto.getHEADINFO().info2string().getHeadinfostr() + 
/* 153 */       "</HEADINFO><BODYINFO>" + 
/* 154 */       tradedto.getBODYINFO().getBodyinfostr() + 
/* 155 */       "</BODYINFO></ROOT>";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) {
/* 161 */     String sendinfo = "";
/* 162 */     sendinfo = String.valueOf(sendinfo) + "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
/* 163 */     sendinfo = String.valueOf(sendinfo) + "<ROOT>";
/* 164 */     sendinfo = String.valueOf(sendinfo) + "<HEADINFO>";
/* 165 */     sendinfo = String.valueOf(sendinfo) + "<TRADECODE>9111</TRADECODE>";
/* 166 */     sendinfo = String.valueOf(sendinfo) + "<RETCODE>00</RETCODE>";
/* 167 */     sendinfo = String.valueOf(sendinfo) + "<RETMSG></RETMSG>";
/* 168 */     sendinfo = String.valueOf(sendinfo) + "<TRADENO>330000101201709051304030000002</TRADENO>";
/* 169 */     sendinfo = String.valueOf(sendinfo) + "<SENDSYSID>330000101</SENDSYSID>";
/* 170 */     sendinfo = String.valueOf(sendinfo) + "<RECEIVESYSID>330700101</RECEIVESYSID> ";
/* 171 */     sendinfo = String.valueOf(sendinfo) + "<ISFILE>0</ISFILE>";
/* 172 */     sendinfo = String.valueOf(sendinfo) + "<FILENAME></FILENAME>";
/* 173 */     sendinfo = String.valueOf(sendinfo) + "<PCH></PCH>";
/* 174 */     sendinfo = String.valueOf(sendinfo) + "<COUNTNUM></COUNTNUM>";
/* 175 */     sendinfo = String.valueOf(sendinfo) + "<THISID></THISID>";
/* 176 */     sendinfo = String.valueOf(sendinfo) + "<THISNUM></THISNUM>";
/* 177 */     sendinfo = String.valueOf(sendinfo) + "<ISEND></ISEND>";
/* 178 */     sendinfo = String.valueOf(sendinfo) + "<OPERATOR>鏉庡垰</OPERATOR>";
/* 179 */     sendinfo = String.valueOf(sendinfo) + "<PARAM1></PARAM1>";
/* 180 */     sendinfo = String.valueOf(sendinfo) + "<PARAM2></PARAM2>";
/* 181 */     sendinfo = String.valueOf(sendinfo) + "<PARAM3></PARAM3>";
/* 182 */     sendinfo = String.valueOf(sendinfo) + "<PARAM4></PARAM4>";
/* 183 */     sendinfo = String.valueOf(sendinfo) + "</HEADINFO>";
/* 184 */     sendinfo = String.valueOf(sendinfo) + "<BODYINFO>";
/* 185 */     sendinfo = String.valueOf(sendinfo) + "<param_3>鎶ユ枃浣撳瓧娈?</param_3>";
/* 186 */     sendinfo = String.valueOf(sendinfo) + "<param_1>鎶ユ枃浣撳瓧娈?</param_1>";
/* 187 */     sendinfo = String.valueOf(sendinfo) + "<param_2>鎶ユ枃浣撳瓧娈?</param_2>";
/* 188 */     sendinfo = String.valueOf(sendinfo) + "</BODYINFO>";
/* 189 */     sendinfo = String.valueOf(sendinfo) + "</ROOT>";
/*     */     
/*     */     try {
/* 192 */       TradeInfoRootDTO dto = readSendXml(sendinfo);
/*     */     }
/* 194 */     catch (AppException e) {
/*     */       
/* 196 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\epsoft\jxwsmi\\utils\XmlUtil.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
