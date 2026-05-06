/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspBlackListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspecialBlackListMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspecialBlackListMgmtQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc52;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc24;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EspecialBlackListMgmtBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private List<Kc52> kc52List;
/*     */   private List<Kc53> kc53List;
/*     */   private Long aaz308;
/*     */   
/*     */   public Long getAaz308() {
/*  29 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/*  32 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public List<Kc52> getKc52List() {
/*  35 */     return this.kc52List;
/*     */   }
/*     */   public void setKc52List(List<Kc52> kc52List) {
/*  38 */     this.kc52List = kc52List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EspecialBlackListMgmtDTO espBlackListQuery(EspecialBlackListMgmtQueryDTO eblmqDTO) throws AppException {
/*  47 */     HBSession session = HBUtil.getHBSession();
/*  48 */     String sql = "";
/*  49 */     if (eblmqDTO.getEaz026().equals("1")) {
/*  50 */       sql = "select a.eaz026,a.eaa033,a.aaz308,b.eac001,b.aac003,b.akc196,sum(b.akc264),count(b.akc196),sum(b.elc007),b.aac001 from Kc53 a,Kc24 b where b.aka130 in ('16','17') and a.aac001=b.aac001 and a.eaz025='4' and a.eaz026='1'";
/*     */     } else {
/*  52 */       sql = "select b.eac001,b.eac001,b.aac003,b.eac001,b.aac003,b.akc196,sum(b.akc264),count(b.akc196),sum(b.elc007),b.aac001 from Kc24 b where b.aka130 in ('16','17') and not exists(from Kc53 a where a.eaz026='1' and a.aac001=b.aac001)";
/*     */     } 
/*  54 */     if (!eblmqDTO.getAac001().equals("")) {
/*  55 */       sql = String.valueOf(sql) + " and b.aac001=" + eblmqDTO.getAac001();
/*     */     }
/*  57 */     if (!eblmqDTO.getEndDate().equals("")) {
/*  58 */       sql = String.valueOf(sql) + " and b.ake010<=" + DateUtil.strDateToNum(eblmqDTO.getEndDate());
/*     */     }
/*  60 */     if (eblmqDTO.getEaz026().equals("1")) {
/*  61 */       sql = String.valueOf(sql) + " group by a.eaz026,a.eaa033,a.aaz308,b.eac001,b.aac003,b.akc196,b.aac001";
/*     */     } else {
/*  63 */       sql = String.valueOf(sql) + " group by b.eac001,b.aac003,b.akc196,b.aac001";
/*     */     } 
/*  65 */     if (!eblmqDTO.getAka120().equals("")) {
/*  66 */       sql = String.valueOf(sql) + " having b.akc196=" + eblmqDTO.getAka120();
/*     */     }
/*  68 */     if (!eblmqDTO.getQfje().equals("")) {
/*  69 */       sql = String.valueOf(sql) + " and sum(b.elc007)>" + eblmqDTO.getQfje();
/*     */     }
/*  71 */     List<?> espList = session.createQuery(sql).list();
/*  72 */     if (espList.isEmpty()) {
/*  73 */       throw new AppException("娌℃湁瀵瑰簲鐨勮褰?);
/*     */     }
/*  75 */     EspecialBlackListMgmtDTO eblmDTO = new EspecialBlackListMgmtDTO();
/*  76 */     eblmDTO.setEspList(espList);
/*  77 */     return eblmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EspecialBlackListMgmtDTO queryEspItem(EspBlackListDTO eblDTO) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     String sql = "from Kc24 where aac001=" + eblDTO.getAac001();
/*  89 */     if (!eblDTO.getStartDate().equals("")) {
/*  90 */       sql = String.valueOf(sql) + " and ake010>" + DateUtil.strDateToNum(eblDTO.getStartDate());
/*     */     }
/*  92 */     if (!eblDTO.getEndDate().equals("")) {
/*  93 */       sql = String.valueOf(sql) + " and ake010<" + DateUtil.strDateToNum(eblDTO.getEndDate());
/*     */     }
/*  95 */     List<Kc24> kc24List = sess.createQuery(sql).list();
/*  96 */     if (kc24List.isEmpty()) {
/*  97 */       throw new AppException("鎵句笉鍒扮粨绠楁槑缁嗕俊鎭?");
/*     */     }
/*  99 */     EspecialBlackListMgmtDTO eblmDTO = new EspecialBlackListMgmtDTO();
/* 100 */     eblmDTO.setKc24List(kc24List);
/* 101 */     return eblmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveBlackList(EspecialBlackListMgmtDTO eblmDTO) throws AppException {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     if (this.aaz308.longValue() != -1L) {
/* 112 */       List<Kc53> dtoList = sess.createQuery("from Kc53 where aaz308=:aaz308").setLong("aaz308", this.aaz308.longValue()).list();
/* 113 */       Kc53 kc53 = dtoList.get(0);
/* 114 */       if (eblmDTO.getFlag().equals("1")) {
/* 115 */         kc53.setEaz026("1");
/* 116 */         kc53.setEaa033(HBUtil.getSysdate());
/*     */       } else {
/* 118 */         kc53.setEaz026("0");
/* 119 */         kc53.setEaa034(HBUtil.getSysdate());
/*     */       } 
/* 121 */       sess.update(kc53);
/*     */     } else {
/* 123 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 124 */       logDto.setAaa121("K10025");
/*     */       
/* 126 */       Kc52 kc52 = new Kc52();
/* 127 */       CopyIgnoreProperty.copy(eblmDTO, kc52);
/* 128 */       sess.save(kc52);
/*     */       
/* 130 */       Kc53 kc53_2 = new Kc53();
/* 131 */       CopyIgnoreProperty.copy(eblmDTO, kc53_2);
/* 132 */       sess.save(kc53_2);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 142 */     Query query = HBUtil.getHBSession().createQuery("from Kc53 a where a.aaz308=:aaz308");
/* 143 */     Query query2 = HBUtil.getHBSession().createQuery("from Kc52 b where b.aaz308=:aaz308");
/* 144 */     query.setLong("aaz308", aaz308.longValue());
/* 145 */     query2.setLong("aaz308", aaz308.longValue());
/* 146 */     this.kc53List = query.list();
/* 147 */     this.kc52List = query2.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 155 */     HBSession sess = HBUtil.getHBSession();
/* 156 */     if (this.kc53List.size() <= 0) {
/* 157 */       throw new AppException("鏃犻粦鍚嶅崟璁板綍!");
/*     */     }
/*     */     
/* 160 */     Kc53 kc53_1 = this.kc53List.get(0);
/* 161 */     kc53_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 162 */     kc53_1.setAae015(HBUtil.getSysdate());
/* 163 */     kc53_1.setAae016("1");
/* 164 */     sess.update(kc53_1);
/*     */     
/* 166 */     Kc52 kc52_1 = this.kc52List.get(0);
/* 167 */     kc52_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 168 */     kc52_1.setAae015(HBUtil.getSysdate());
/* 169 */     kc52_1.setAae016("1");
/* 170 */     sess.update(kc52_1);
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 174 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\blacklistmgmt\bs\EspecialBlackListMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
