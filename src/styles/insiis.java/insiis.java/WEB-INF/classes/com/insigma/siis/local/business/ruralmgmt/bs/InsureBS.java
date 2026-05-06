/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport1.LastInfoDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.insurereg.InsureDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class InsureBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   InsureDTO savedto;
/*     */   
/*     */   public InsureDTO getSavedto() {
/*  28 */     return this.savedto;
/*     */   }
/*     */   
/*     */   public void setSavedto(InsureDTO savedto) {
/*  32 */     this.savedto = savedto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */   
/*     */   public LastInfoDTO getLastInfo(Long aac001) throws AppException {
/*  45 */     LastInfoDTO dto = new LastInfoDTO();
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     List<Acn0> li_acn0 = sess.createQuery("from Acn0 where aac001=" + aac001).list();
/*  48 */     if (li_acn0.size() > 0) {
/*  49 */       CopyIgnoreProperty.copy(li_acn0.get(0), dto);
/*     */     }
/*  51 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='14' and aac001=" + aac001).list();
/*  52 */     if (li_ac20.size() > 0) {
/*  53 */       dto.setAaz001(((Ac20)li_ac20.get(0)).getAaz001());
/*  54 */       dto.setAaz159(((Ac20)li_ac20.get(0)).getAaz159());
/*  55 */       List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + dto.getAaz001()).list();
/*  56 */       dto.setAab001(((Ab01)li_ab01.get(0)).getAab001());
/*  57 */       List<Ae10> li_ae10 = sess.createQuery("from Ae10 where aaz001=" + dto.getAaz001()).list();
/*  58 */       dto.setAab004(((Ae10)li_ae10.get(0)).getAab004());
/*     */     } 
/*  60 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Acn0 getErz001(Long aac001) {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     List<Acn0> li_acn0 = sess.createQuery("from Acn0 where aac001=" + aac001).list();
/*  68 */     String str = null;
/*  69 */     if (li_acn0.size() > 0) {
/*  70 */       return li_acn0.get(0);
/*     */     }
/*  72 */     return null;
/*     */   }
/*     */   public void searchperson(Long aac001) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  77 */     String hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='14'";
/*  78 */     Query query = sess.createQuery(hql);
/*  79 */     query.setLong("aac001", aac001.longValue());
/*  80 */     List<Ac02> Ac02List = query.list();
/*     */ 
/*     */     
/*  83 */     String hql1 = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140='14'";
/*  84 */     Query query1 = sess.createQuery(hql1);
/*  85 */     query1.setLong("aac001", aac001.longValue());
/*  86 */     List<Ac20> Ac20List = query1.list();
/*     */     
/*  88 */     if (Ac02List.size() > 0 || Ac20List.size() > 0) {
/*  89 */       throw new AppException("璇ヤ汉鍛樺凡缁忓弬淇濊褰?);
/*     */     }
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  94 */     SysCal syscal = new SysCal();
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/*  99 */     String hql = "from Ac02 ac where ac.aac001=:aac001 and ac.aae140='14'";
/* 100 */     Query query = sess.createQuery(hql);
/* 101 */     query.setLong("aac001", this.savedto.getAac001().longValue());
/* 102 */     Ac02 ac02_12 = (Ac02)query.uniqueResult();
/*     */     
/* 104 */     String hql1 = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140='14'";
/* 105 */     Query query1 = sess.createQuery(hql1);
/* 106 */     query1.setLong("aac001", this.savedto.getAac001().longValue());
/* 107 */     Ac20 ac20_12 = (Ac20)query1.uniqueResult();
/*     */     
/* 109 */     if (ac02_12 == null && ac20_12 == null) {
/*     */       
/* 111 */       Ac02 ac02 = new Ac02();
/* 112 */       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 113 */       ac02.setAaz159(aaz159);
/* 114 */       ac02.setAaz308(this.savedto.getAaz308());
/* 115 */       ac02.setEaz132("1");
/* 116 */       ac02.setAaa027("330400");
/* 117 */       ac02.setAac001(this.savedto.getAac001());
/* 118 */       ac02.setAae140("14");
/* 119 */       ac02.setAae030(Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01"));
/* 120 */       ac02.setAic001(Long.valueOf(0L));
/* 121 */       ac02.setAac033(Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01"));
/* 122 */       ac02.setAae206(syscal.getOpym());
/* 123 */       ac02.setEac070("0");
/* 124 */       ac02.setAac008("1");
/* 125 */       ac02.setAab050(Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01"));
/* 126 */       ac02.setAae011("鍐滀繚铏氭嫙");
/* 127 */       ac02.setAae036(HBUtil.getSysdate());
/* 128 */       ac02.setEac086("1");
/* 129 */       ac02.setAae002(syscal.getOpym());
/* 130 */       sess.save(ac02);
/*     */ 
/*     */       
/* 133 */       Ac20 ac20 = new Ac20();
/* 134 */       ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 135 */       ac20.setAaz159(aaz159);
/* 136 */       ac20.setAaz308(this.savedto.getAaz308());
/* 137 */       ac20.setEaz132("1");
/* 138 */       ac20.setAaa027("330400");
/* 139 */       ac20.setAaz001(Long.valueOf(this.savedto.getAaz001_1()));
/* 140 */       ac20.setAac001(this.savedto.getAac001());
/* 141 */       ac20.setAae140("14");
/* 142 */       ac20.setEac066("70");
/* 143 */       ac20.setAac013("");
/* 144 */       ac20.setAaz289(Long.valueOf("1401"));
/* 145 */       ac20.setAaz289(Long.valueOf("0"));
/* 146 */       ac20.setAab033("1");
/* 147 */       ac20.setAae030(Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01"));
/* 148 */       ac20.setAic020(Double.valueOf("0.0"));
/* 149 */       ac20.setAac031("1");
/* 150 */       ac20.setAae011("鍐滀繚铏氭嫙");
/* 151 */       ac20.setAae036(HBUtil.getSysdate());
/* 152 */       ac20.setEzd001("00");
/* 153 */       ac20.setAae002(syscal.getOpym());
/* 154 */       ac20.setAac013(this.savedto.getAac013());
/*     */       
/* 156 */       sess.save(ac20);
/*     */     } 
/* 158 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\InsureBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
