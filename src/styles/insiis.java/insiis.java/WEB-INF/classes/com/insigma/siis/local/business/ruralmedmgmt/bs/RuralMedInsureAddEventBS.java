/*     */ package WEB.com.insigma.siis.local.business.ruralmedmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureAddDTO;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac06;
/*     */ import com.insigma.siis.local.business.ruralmedmgmt.entity.Ac07;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RuralMedInsureAddEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private RuralMedInsureAddDTO rmInsAddDTO;
/*     */   private Long aaz308;
/*     */   
/*     */   public Object save() throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query queryAc06 = sess.createQuery("from Ac06 a where a.eaz089=:eaz089");
/*  33 */     queryAc06.setLong("eaz089", this.rmInsAddDTO.getEaz089().longValue());
/*  34 */     List<Ac06> list = queryAc06.list();
/*  35 */     if (list.size() <= 0) {
/*  36 */       throw new AppException("鏈壘鍒扮浉鍏充汉鍛樹俊鎭紒");
/*     */     }
/*  38 */     Ac06 ac06 = list.get(0);
/*  39 */     if (ac06.getEac100().equals("1")) {
/*  40 */       Query queryAc07 = sess.createQuery("from Ac07 a where a.eaz089=:eaz089");
/*  41 */       queryAc07.setLong("eaz089", ac06.getEaz089().longValue());
/*  42 */       List<Ac07> listAc07 = queryAc07.list();
/*  43 */       if (listAc07.size() > 0) {
/*  44 */         String eaz090 = ((Ac07)listAc07.get(0)).getEaz090();
/*  45 */         if (!eaz090.equals("0")) {
/*  46 */           throw new AppException("璇ヤ汉鍛樺凡杩涜鍙備繚锛?);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  52 */         Ac07 ac07_new = new Ac07();
/*  53 */         BeanUtil.propertyCopy(ac06, ac07_new);
/*  54 */         ac07_new.setEaz090(this.rmInsAddDTO.getEaz090());
/*  55 */         ac07_new.setEac099("");
/*  56 */         ac07_new.setAaz289(this.rmInsAddDTO.getAaz289());
/*  57 */         ac07_new.setEac114("0");
/*  58 */         ac07_new.setAaz308(this.rmInsAddDTO.getAaz308());
/*     */         
/*  60 */         Ac07 ac07 = listAc07.get(0);
/*  61 */         sess.delete(ac07);
/*     */         
/*  63 */         sess.flush();
/*  64 */         sess.flush();
/*     */         
/*  66 */         sess.save(ac07_new);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/*  71 */       Ac07 ac07 = new Ac07();
/*  72 */       BeanUtil.propertyCopy(ac06, ac07);
/*  73 */       ac07.setEaz090(this.rmInsAddDTO.getEaz090());
/*     */       
/*  75 */       ac07.setAaz289(this.rmInsAddDTO.getAaz289());
/*  76 */       ac07.setEac114("0");
/*  77 */       ac07.setAaz308(this.rmInsAddDTO.getAaz308());
/*  78 */       sess.save(ac07);
/*  79 */       ac06.setEac100("1");
/*  80 */       sess.update(ac06);
/*     */     } 
/*  82 */     sess.flush();
/*  83 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  87 */     this.aaz308 = aaz308;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  93 */     Date aae036 = DateUtil.getSqlDate((new SysCal()).getSysdate());
/*     */     try {
/*  95 */       CallableStatement proc = sess.connection().prepareCall(
/*  96 */           "{call SBP_DENIZENMEDICAREMGMT.p_Denizenaudit(?,?,?,?,?)}");
/*  97 */       proc.setLong(1, this.aaz308.longValue());
/*  98 */       proc.setString(2, aae011);
/*  99 */       proc.setDate(3, aae036);
/* 100 */       proc.registerOutParameter(4, 4);
/* 101 */       proc.registerOutParameter(5, 12);
/* 102 */       proc.execute();
/* 103 */       int return_ret = proc.getInt(4);
/* 104 */       String return_msg = proc.getString(5);
/* 105 */       proc.close();
/* 106 */       if (return_ret == -1) {
/* 107 */         throw new AppException(return_msg);
/*     */       }
/* 109 */     } catch (Exception e) {
/* 110 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public RuralMedInsureAddDTO getRmInsAddDTO() {
/* 115 */     return this.rmInsAddDTO;
/*     */   }
/*     */   public void setRmInsAddDTO(RuralMedInsureAddDTO rmInsAddDTO) {
/* 118 */     this.rmInsAddDTO = rmInsAddDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTown(String eaz076) throws AppException {
/* 129 */     Query query = HBUtil.getHBSession().createQuery("select a.aaa105 from Aa10 a where a.aaa100='EAZ076' and a.aaa102=:aaa102");
/* 130 */     query.setString("aaa102", eaz076);
/* 131 */     List<String> list = query.list();
/* 132 */     if (list.size() <= 0) {
/* 133 */       return "";
/*     */     }
/* 135 */     return list.get(0);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmedmgmt\bs\RuralMedInsureAddEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
