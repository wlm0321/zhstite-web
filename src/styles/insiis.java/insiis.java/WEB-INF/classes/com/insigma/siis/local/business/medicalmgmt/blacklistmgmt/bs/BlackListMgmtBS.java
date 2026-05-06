/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc52;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc53;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BlackListMgmtBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private List<Kc53> kc53List;
/*     */   private List<Kc52> kc52List;
/*     */   
/*     */   public BlackListMgmtDTO blackListQuery(BlackListQueryDTO blqDTO) throws AppException {
/*  32 */     HBSession session = HBUtil.getHBSession();
/*  33 */     String sql = "select a.aaz308,b.aac001,a.eaz025,b.aac003,b.eac001,b.aae135, to_char(a.eaa033,'yyyymmdd'),to_char(a.eaa034,'yyyymmdd'),a.eae020,a.aae013,d.aab004,a.eaz026  from Kc53 a, Ac01 b, Ac20 c, Ae10 d  where b.aac001 = a.aac001 and c.aaz159=a.aaz159 and d.Aaz001 = c.aaz001 and c.aae140='20' and a.eaz026='1' and a.aae016='1' ";
/*     */ 
/*     */ 
/*     */     
/*  37 */     if (!blqDTO.getAac001().equals("")) {
/*  38 */       sql = String.valueOf(sql) + " and b.aac001=" + blqDTO.getAac001();
/*     */     }
/*  40 */     if (!blqDTO.getEaz025().equals("")) {
/*  41 */       sql = String.valueOf(sql) + " and a.eaz025=" + blqDTO.getEaz025().trim();
/*     */     }
/*  43 */     if (!blqDTO.getEaa032().equals("")) {
/*  44 */       sql = String.valueOf(sql) + " and to_char(a.eaa033,'yyyymmdd')<='" + blqDTO.getEaa032().trim() + "' and to_char(a.eaa034,'yyyymmdd')>='" + blqDTO.getEaa032().trim() + "'";
/*     */     }
/*  46 */     if (!blqDTO.getEaa033().equals("")) {
/*  47 */       sql = String.valueOf(sql) + " and to_char(a.eaa033,'yyyymmdd')>='" + blqDTO.getEaa033().trim() + "'";
/*     */     }
/*  49 */     if (!blqDTO.getEaa034().equals("")) {
/*  50 */       sql = String.valueOf(sql) + " and to_char(a.eaa034,'yyyymmdd')<='" + blqDTO.getEaa034().trim() + "'";
/*     */     }
/*  52 */     if (!blqDTO.getAae013().equals("")) {
/*  53 */       sql = String.valueOf(sql) + " and a.aae013 like '%" + blqDTO.getAae013().trim() + "%'";
/*     */     }
/*  55 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/*  56 */     List<?> blackList = sQLQuery.list();
/*  57 */     blackList.isEmpty();
/*     */ 
/*     */     
/*  60 */     BlackListMgmtDTO blmDTO = new BlackListMgmtDTO();
/*  61 */     blmDTO.setBlackList(blackList);
/*  62 */     return blmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveBlackList(BlackListMgmtDTO blmDTO) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     Kc52 kc52 = new Kc52();
/*  73 */     CopyIgnoreProperty.copy(blmDTO, kc52);
/*  74 */     kc52.setAae016("0");
/*  75 */     sess.save(kc52);
/*  76 */     if (!blmDTO.getFlag().equals("2")) {
/*  77 */       String sql = "select * from Kc53 where aac001=" + blmDTO.getAac001() + " and eaz026='1' and aae016='1'" + 
/*  78 */         " and ((to_char(eaa033,'yyyymmdd')<=" + blmDTO.getEaa033() + " and to_char(eaa034,'yyyymmdd')>=" + blmDTO.getEaa033() + ") " + 
/*  79 */         " or (to_char(eaa033,'yyyymmdd')<=" + blmDTO.getEaa034() + " and to_char(eaa034,'yyyymmdd')>=" + blmDTO.getEaa034() + ")" + 
/*  80 */         " or (to_char(eaa033,'yyyymmdd')<=" + blmDTO.getEaa033() + " and to_char(eaa034,'yyyymmdd')>=" + blmDTO.getEaa034() + "))";
/*  81 */       if (blmDTO.getAaz307().longValue() > 0L) {
/*  82 */         sql = String.valueOf(sql) + " and aaz308<>" + blmDTO.getAaz307();
/*     */       }
/*  84 */       SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  85 */       if (!sQLQuery.list().isEmpty()) {
/*  86 */         throw new AppException("瀛樺湪鏈夋晥闄愬埗璁板綍!");
/*     */       }
/*     */       
/*  89 */       if (blmDTO.getFlag().equals("3")) {
/*  90 */         Kc53 detkc53 = (Kc53)sess.get(Kc53.class, blmDTO.getAaz307());
/*  91 */         detkc53.setEaz026("0");
/*  92 */         sess.update(detkc53);
/*     */       } 
/*  94 */       Kc53 kc53 = new Kc53();
/*  95 */       CopyIgnoreProperty.copy(blmDTO, kc53);
/*  96 */       kc53.setEaz026("0");
/*  97 */       kc53.setAae016("0");
/*  98 */       sess.save(kc53);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 109 */     Query query2 = HBUtil.getHBSession().createQuery("from Kc52 b where b.aaz308=:aaz308");
/* 110 */     query2.setLong("aaz308", aaz308.longValue());
/* 111 */     this.kc52List = query2.list();
/* 112 */     if (((Kc52)this.kc52List.get(0)).getAaz307().longValue() > 0L) {
/* 113 */       Query query = HBUtil.getHBSession().createQuery("from Kc53 a where a.aaz308=:aaz308");
/* 114 */       query.setLong("aaz308", ((Kc52)this.kc52List.get(0)).getAaz307().longValue());
/* 115 */       this.kc53List = query.list();
/*     */     } else {
/*     */       
/* 118 */       Query query = HBUtil.getHBSession().createQuery("from Kc53 a where a.aaz308=:aaz308");
/* 119 */       query.setLong("aaz308", aaz308.longValue());
/* 120 */       this.kc53List = query.list();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     Kc52 kc52 = this.kc52List.get(0);
/* 130 */     kc52.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 131 */     kc52.setAae015(HBUtil.getSysdate());
/* 132 */     kc52.setAae016("1");
/* 133 */     sess.update(kc52);
/*     */     
/* 135 */     Kc53 kc53 = this.kc53List.get(0);
/* 136 */     kc53.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 137 */     kc53.setAae015(HBUtil.getSysdate());
/* 138 */     kc53.setAae016("1");
/* 139 */     if (kc52.getAaz307().longValue() > 0L) {
/* 140 */       kc53.setEaz026("0");
/* 141 */       kc53.setAae016("1");
/* 142 */       sess.update(kc53);
/* 143 */       if (kc52.getEaz028().equals("13")) {
/* 144 */         Kc53 kc53new = (Kc53)sess.get(Kc53.class, kc52.getAaz308());
/* 145 */         kc53new.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 146 */         kc53new.setAae015(HBUtil.getSysdate());
/* 147 */         kc53new.setEaz026("1");
/* 148 */         kc53new.setAae016("1");
/* 149 */         sess.update(kc53new);
/*     */       } 
/*     */     } else {
/*     */       
/* 153 */       kc53.setEaz026("1");
/* 154 */       kc53.setAae016("1");
/* 155 */       sess.update(kc53);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 160 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kc41> getDYHMD(Long aac001) {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/* 170 */     List<Kc41> dtoList = sess.createQuery("from Kc41 where aka083 in ('31','32','34','46') and aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/* 171 */     if (dtoList.size() == 0) {
/* 172 */       return null;
/*     */     }
/* 174 */     return dtoList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\blacklistmgmt\bs\BlackListMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
