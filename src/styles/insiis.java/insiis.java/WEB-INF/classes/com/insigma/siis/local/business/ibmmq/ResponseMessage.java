/*     */ package WEB.com.insigma.siis.local.business.ibmmq;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.ibmmq.Adfb;
/*     */ import com.insigma.siis.local.business.ibmmq.Adfd;
/*     */ import com.insigma.siis.local.business.ibmmq.RequestMessage;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class ResponseMessage
/*     */ {
/*     */   private String xml;
/*     */   
/*     */   public String getXml() {
/*  19 */     return this.xml;
/*     */   }
/*     */   
/*     */   public void setXml(String xml) {
/*  23 */     this.xml = xml;
/*     */   }
/*     */   
/*     */   public String getSignFromResponse(String str, String sign) {
/*     */     String temp;
/*  28 */     int pos1 = str.indexOf("<" + sign + ">");
/*  29 */     int pos2 = str.indexOf("</" + sign + ">");
/*     */ 
/*     */ 
/*     */     
/*  33 */     if (pos1 < 0 || pos2 < 0 || pos2 <= pos1) {
/*     */       
/*  35 */       temp = null;
/*     */     } else {
/*  37 */       temp = str.substring(pos1 + sign.length() + 2, pos2);
/*     */     } 
/*     */     
/*  40 */     return temp;
/*     */   }
/*     */   
/*     */   public List<String> getMultipleFromResponse(String str, String sign) {
/*  44 */     ArrayList<String> lists = new ArrayList<String>();
/*  45 */     for (int i = 0;; i++) {
/*  46 */       int pos1 = str.indexOf("<" + sign + ">");
/*  47 */       int pos2 = str.indexOf("</" + sign + ">");
/*     */       
/*  49 */       if (pos1 < 0 || pos2 < 0 || pos2 <= pos1) {
/*     */         break;
/*     */       }
/*     */       
/*  53 */       lists.add(str.substring(pos1 + sign.length() + 2, pos2));
/*  54 */       str = str.substring(pos2);
/*     */     } 
/*     */ 
/*     */     
/*  58 */     return lists;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void XmlToInfo1007(Long mqjsbh) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     Query queryAdfd = sess.createQuery("from Adfd where mqjsbh=:mqjsbh and mqjsbj='0' ");
/*  66 */     queryAdfd.setLong("mqjsbh", mqjsbh.longValue());
/*  67 */     List<Adfd> adfds = queryAdfd.list();
/*  68 */     if (adfds.size() > 0) {
/*  69 */       String mqjsnr = ((Adfd)adfds.get(0)).getMqjsnr();
/*  70 */       List<String> lists = getMultipleFromResponse(mqjsnr, "value");
/*  71 */       for (int i = 0; i < lists.size(); i++) {
/*  72 */         String[] temp = ((String)lists.get(i)).split("|");
/*     */         
/*  74 */         Long PreSysID = Long.valueOf(temp[0]);
/*  75 */         Long PreNo = Long.valueOf(temp[1]);
/*  76 */         Long PreYear = Long.valueOf(temp[2]);
/*  77 */         Long PreMONTH = Long.valueOf(temp[3]);
/*  78 */         Long PREDAY = Long.valueOf(temp[4]);
/*  79 */         String EnterCode = temp[5];
/*  80 */         Double TotalMoney = Double.valueOf(temp[6]);
/*  81 */         String PayMode = temp[7];
/*  82 */         String Billno = temp[8];
/*  83 */         String STATUS = temp[9];
/*  84 */         Long PAYDATE = Long.valueOf(temp[10]);
/*     */         
/*  86 */         Query queryAdfb = sess.createQuery("from Adfb PreNo=:PreNo and PreYear=:PreYear and PreMONTH=:PreMONTH and PREDAY=:PREDAY");
/*  87 */         queryAdfb.setLong("PreNo", PreNo.longValue());
/*  88 */         queryAdfb.setLong("PreYear", PreYear.longValue());
/*  89 */         queryAdfb.setLong("PreMONTH", PreMONTH.longValue());
/*  90 */         queryAdfb.setLong("PREDAY", PREDAY.longValue());
/*  91 */         List<Adfb> adfbList = queryAdfb.list();
/*  92 */         if (adfbList.size() > 0 && 
/*  93 */           TotalMoney.doubleValue() - ((Adfb)adfbList.get(0)).getTotalmoney().doubleValue() == 0.0D) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  98 */           RequestMessage requestMessage = new RequestMessage();
/*  99 */           String yyyymmdd = mqjsnr.substring(3, 10);
/* 100 */           String str1 = requestMessage.toXmlReplySuccess(yyyymmdd, PreNo.toString(), "0101", String.valueOf(mqjsnr.length()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void XmlToInfo1003(Long mqjsbh) throws AppException {}
/*     */ 
/*     */   
/*     */   public void XmlToInfo1006(Long mqjsbh) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Query queryAdfd = sess.createQuery("from Adfd where mqjsbh=:mqjsbh and mqjsbj='0' ");
/* 114 */     queryAdfd.setLong("mqjsbh", mqjsbh.longValue());
/* 115 */     List<Adfd> adfds = queryAdfd.list();
/* 116 */     if (adfds.size() > 0) {
/* 117 */       String mqjsnr = ((Adfd)adfds.get(0)).getMqjsnr();
/* 118 */       List<String> lists = getMultipleFromResponse(mqjsnr, "value");
/* 119 */       for (int i = 0; i < lists.size(); i++) {
/* 120 */         String[] temp = ((String)lists.get(i)).split("|");
/*     */         
/* 122 */         Long PreSysID = Long.valueOf(temp[0]);
/* 123 */         Long PreNo = Long.valueOf(temp[1]);
/* 124 */         Long PreYear = Long.valueOf(temp[2]);
/* 125 */         String EnterCode = temp[3];
/* 126 */         String Canceled = temp[4];
/*     */         
/* 128 */         Query queryAdfb = sess.createQuery("from Adfb PreNo=:PreNo and PreYear=:PreYear");
/* 129 */         queryAdfb.setLong("PreNo", PreNo.longValue());
/* 130 */         queryAdfb.setLong("PreYear", PreYear.longValue());
/* 131 */         List<Adfb> adfbList = queryAdfb.list();
/* 132 */         if (adfbList.size() > 0) {
/* 133 */           if (Canceled.equals("0"))
/*     */           {
/* 135 */             ((Adfb)adfbList.get(0)).setCanceled("0");
/*     */           }
/* 137 */           if (Canceled.equals("1"))
/*     */           {
/* 139 */             ((Adfb)adfbList.get(0)).setCanceled("1");
/*     */           }
/* 141 */           sess.update(adfbList.get(0));
/*     */ 
/*     */ 
/*     */           
/* 145 */           RequestMessage requestMessage = new RequestMessage();
/* 146 */           String yyyymmdd = mqjsnr.substring(3, 10);
/* 147 */           String str1 = requestMessage.toXmlReplySuccess(yyyymmdd, PreNo.toString(), "0101", String.valueOf(mqjsnr.length()));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ibmmq\ResponseMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
