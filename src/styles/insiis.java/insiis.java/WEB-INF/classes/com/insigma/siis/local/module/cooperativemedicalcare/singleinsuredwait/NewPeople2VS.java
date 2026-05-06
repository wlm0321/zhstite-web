/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.singleinsuredwait;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ZhenAndCunDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class NewPeople2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public ZhenAndCunDTO zhenAndCunByAaz001(Long aaz001) throws AppException {
/*  37 */     return (new HZYLnewpeopleBS()).zhenAndCunByAaz001(aaz001);
/*     */   }
/*     */   
/*     */   public Ac01 aac001_find(String eac001) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query queryAc01 = sess.createQuery("from Ac01 where eac001=:eac001");
/*  43 */     queryAc01.setString("eac001", eac001);
/*  44 */     List<Ac01> ac01List = queryAc01.list();
/*  45 */     if (ac01List.size() > 0) {
/*  46 */       return ac01List.get(0);
/*     */     }
/*  48 */     return null;
/*     */   }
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
/*     */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/*  69 */     return (new HZYLnewpeopleBS()).getACN2_2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean opinionHZYL(Long aaz001) throws AppException {
/*  77 */     return (new HZYLnewpeopleBS()).opinionHZYL(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getJBdjcx(Long aac001) throws AppException {
/*  88 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/*  89 */     List<FindJBPeopleDTO> dtoLst = bs.getJBdjcx(aac001);
/*  90 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/*  91 */       return false;
/*     */     }
/*  93 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(HZYLSaveDTO dto) throws AppException {
/* 102 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 103 */     Long aaz002 = null;
/*     */     try {
/* 105 */       aaz002 = BusinessLogBS.initializeBusLog("N20001", "1");
/* 106 */     } catch (Exception e) {
/* 107 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 109 */     dto.setAaz002(aaz002);
/* 110 */     if (dto.getEac167() != null && "03".equals(dto.getEac167())) {
/* 111 */       String aac006 = dto.getAae135().substring(6, 14);
/* 112 */       String joinDate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 113 */       Long aac006Year = Long.valueOf(aac006.trim().substring(0, 4).trim());
/* 114 */       Long aac006Month = Long.valueOf(aac006.trim().substring(4, 6).trim());
/* 115 */       Long aac006Day = Long.valueOf(aac006.trim().substring(6, 8).trim());
/*     */       
/* 117 */       Long joinDateYear = Long.valueOf(joinDate.trim().substring(0, 4).trim());
/* 118 */       Long joinDateMonth = Long.valueOf(joinDate.trim().substring(4, 6).trim());
/* 119 */       Long joinDateDay = Long.valueOf(joinDate.trim().substring(6, 8).trim());
/*     */       
/* 121 */       if (joinDateYear.longValue() < aac006Year.longValue())
/* 122 */         throw new AppException("鍑虹敓鏃ユ湡鏈夎"); 
/* 123 */       if (joinDateYear.longValue() - aac006Year.longValue() == 0L) {
/* 124 */         if (Long.valueOf(joinDate.trim()).longValue() - Long.valueOf(aac006.trim()).longValue() > 300L) {
/* 125 */           throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */         }
/* 127 */       } else if (joinDateYear.longValue() - aac006Year.longValue() == 1L) {
/* 128 */         if (joinDateMonth.longValue() - aac006Month.longValue() >= -9L)
/*     */         {
/* 130 */           if (joinDateMonth.longValue() - aac006Month.longValue() == -9L) {
/* 131 */             if (joinDateDay.longValue() > aac006Day.longValue()) {
/* 132 */               throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */             }
/*     */           } else {
/* 135 */             throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */           }  } 
/*     */       } else {
/* 138 */         throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 143 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 144 */     bs.save(dto);
/* 145 */     bs.saveAcp3(dto);
/* 146 */     AuditManager.addAudit(aaz002);
/* 147 */     return aaz002;
/*     */   }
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 162 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 164 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 165 */     query.setLong("aaz002", aaz002.longValue());
/* 166 */     List<Aa50> listAa50 = query.list();
/*     */     
/* 168 */     if (listAa50.size() <= 0) {
/* 169 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 171 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 172 */     for (int i = 0; i < listAa50.size(); i++) {
/* 173 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 175 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 176 */         bs.audit1(aa50.getAaz308());
/*     */       }
/* 178 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 179 */         bs.audit2(aa50.getAaz308());
/*     */       } 
/*     */     } 
/*     */     
/* 183 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean judgePeopleWait(Long aac001) throws AppException {
/* 188 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 189 */     return bs.judgePeopleWait(aac001);
/*     */   }
/*     */   
/*     */   public void saveAcp3(HZYLSaveDTO dto) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\singleinsuredwait\NewPeople2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
