/*     */ package WEB.com.insigma.siis.local.business.injury.entity;
/*     */ 
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SYWMessage
/*     */ {
/*     */   private Long aaz308;
/*     */   private Long aaz002;
/*     */   private Long aac001;
/*     */   private String sendflag;
/*     */   private String aae006;
/*     */   private String aae007;
/*     */   private String eac101;
/*     */   private String messagecontent;
/*     */   private String aaa121;
/*     */   private String functionid;
/*     */   private String opflag;
/*     */   private String addressee;
/*     */   
/*     */   public void save() {
/*  28 */     if (this.functionid == null || "".equals(this.functionid)) {
/*  29 */       setFunctionid(SysfunctionManager.getModuleSysfunction().getFunctionid());
/*     */     }
/*  31 */     setOpflag("0");
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     sess.save(this);
/*     */   }
/*     */   public static void aduit(Long aaz308, Long aaz002) {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     List<com.insigma.siis.local.business.injury.entity.SYWMessage> sywm = null;
/*  38 */     if (aaz308 != null) {
/*  39 */       sywm = sess.createQuery("from SYWMessage where aaz308=" + aaz308).list();
/*  40 */       if (sywm == null || sywm.size() < 0)
/*  41 */         sywm = sess.createQuery("from SYWMessage where aaz002=" + aaz002).list(); 
/*  42 */       if (sywm.size() > 1) {
/*  43 */         sywm = sess.createQuery("from SYWMessage where aaz308=" + aaz308 + " and aaz002=" + aaz002).list();
/*     */       }
/*     */     } else {
/*  46 */       sywm = sess.createQuery("from SYWMessage where aaz002=" + aaz002 + " and opflag='0'").list();
/*     */     } 
/*  48 */     for (int i = 0; i < sywm.size(); i++) {
/*  49 */       ((com.insigma.siis.local.business.injury.entity.SYWMessage)sywm.get(i)).setOpflag("1");
/*  50 */       sess.update(sywm.get(i));
/*     */     } 
/*     */   }
/*     */   public String getFunctionid() {
/*  54 */     return this.functionid;
/*     */   }
/*     */   public void setFunctionid(String functionid) {
/*  57 */     this.functionid = functionid;
/*     */   }
/*     */   public String getOpflag() {
/*  60 */     return this.opflag;
/*     */   }
/*     */   public void setOpflag(String opflag) {
/*  63 */     this.opflag = opflag;
/*     */   }
/*     */   public Long getAaz308() {
/*  66 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/*  69 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public Long getAaz002() {
/*  72 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/*  75 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAac001() {
/*  78 */     return this.aac001;
/*     */   }
/*     */   public void setAac001(Long aac001) {
/*  81 */     this.aac001 = aac001;
/*     */   }
/*     */   public String getSendflag() {
/*  84 */     return this.sendflag;
/*     */   }
/*     */   public void setSendflag(String sendflag) {
/*  87 */     this.sendflag = sendflag;
/*     */   }
/*     */   public String getAae006() {
/*  90 */     return this.aae006;
/*     */   }
/*     */   public void setAae006(String aae006) {
/*  93 */     this.aae006 = aae006;
/*     */   }
/*     */   public String getAae007() {
/*  96 */     return this.aae007;
/*     */   }
/*     */   public void setAae007(String aae007) {
/*  99 */     this.aae007 = aae007;
/*     */   }
/*     */   public String getEac101() {
/* 102 */     return this.eac101;
/*     */   }
/*     */   public void setEac101(String eac101) {
/* 105 */     this.eac101 = eac101;
/*     */   }
/*     */   public String getMessagecontent() {
/* 108 */     return this.messagecontent;
/*     */   }
/*     */   public void setMessagecontent(String messagecontent) {
/* 111 */     this.messagecontent = messagecontent;
/*     */   }
/*     */   public String getAaa121() {
/* 114 */     return this.aaa121;
/*     */   }
/*     */   public void setAaa121(String aaa121) {
/* 117 */     this.aaa121 = aaa121;
/*     */   }
/*     */   public String getAddressee() {
/* 120 */     return this.addressee;
/*     */   }
/*     */   public void setAddressee(String addressee) {
/* 123 */     this.addressee = addressee;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\entity\SYWMessage.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
