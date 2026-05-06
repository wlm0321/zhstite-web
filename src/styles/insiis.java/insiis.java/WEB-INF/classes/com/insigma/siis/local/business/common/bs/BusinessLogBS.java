/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class BusinessLogBS
/*     */   extends BSSupport
/*     */ {
/*     */   private static Long getBusinessPeriod(String busType) throws AppException {
/*  29 */     SysCal sysCal = new SysCal();
/*  30 */     if (busType.equals("1"))
/*  31 */       return sysCal.getOpym(); 
/*  32 */     if (busType.equals("2"))
/*     */     {
/*  34 */       return sysCal.getPyym();
/*     */     }
/*  36 */     throw new AppException("涓氬姟绫诲瀷閿欒");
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
/*     */   public static final Long initializeBusLog(String aaa121, String busType) throws AppException {
/*  48 */     BusinessLogDTO busLogDTO = new BusinessLogDTO();
/*  49 */     busLogDTO.setAaa121(aaa121);
/*  50 */     busLogDTO.setBusType(busType);
/*  51 */     return initializeBusLog(busLogDTO);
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
/*     */   public static final Long initializeBusLog(BusinessLogDTO busLogDTO) throws AppException {
/*  70 */     if (busLogDTO.getAaa121() == null || busLogDTO.getBusType() == null) {
/*  71 */       throw new AppException("涓氬姟绫诲瀷缂栫爜銆佷笟鍔＄被鍨嬮敊璇?");
/*     */     }
/*  73 */     Ae02 ae02 = new Ae02();
/*  74 */     ae02.setAaa114(busLogDTO.getAaa114());
/*  75 */     ae02.setAae215(busLogDTO.getAae215());
/*     */ 
/*     */     
/*  78 */     Long id = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ002")));
/*  79 */     ae02.setAaz002(id);
/*  80 */     ae02.setAaa121(busLogDTO.getAaa121());
/*  81 */     if (busLogDTO.getAae002() != null) {
/*  82 */       ae02.setAae002(busLogDTO.getAae002());
/*     */     } else {
/*  84 */       ae02.setAae002(getBusinessPeriod(busLogDTO.getBusType()));
/*     */     } 
/*     */     
/*  87 */     ae02.setAae216(DateUtil.sysDateToNum());
/*     */     
/*  89 */     if (busLogDTO.getAae217() == null) {
/*  90 */       busLogDTO.setAae217(HBUtil.getSysdate());
/*     */     }
/*  92 */     ae02.setAae217(busLogDTO.getAae217());
/*     */ 
/*     */     
/*  95 */     ae02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */     ae02.setAae016("0");
/*     */     
/*  98 */     HBUtil.getHBSession().save(ae02);
/*  99 */     return ae02.getAaz002();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void auditBusLog(Long aaz002, String aae016, String busType) throws AppException {
/* 109 */     BusinessLogDTO busLogDTO = new BusinessLogDTO();
/* 110 */     busLogDTO.setAaz002(aaz002);
/* 111 */     busLogDTO.setAae016(aae016);
/* 112 */     busLogDTO.setBusType(busType);
/* 113 */     auditBusLog(busLogDTO);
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
/*     */   public static final void auditBusLog(BusinessLogDTO busLogDTO) throws AppException {
/* 130 */     if (busLogDTO.getAaz002() == null || busLogDTO.getBusType() == null) {
/* 131 */       throw new AppException("涓氬姟鏃ュ織ID閿欒銆佷笟鍔＄被鍨嬮敊璇?");
/*     */     }
/* 133 */     Ae02 ae02 = (Ae02)HBUtil.getHBSession().load(Ae02.class, busLogDTO.getAaz002());
/*     */ 
/*     */     
/* 136 */     if (busLogDTO.getAae016() == null) {
/* 137 */       throw new AppException("澶嶆牳鏍囧織閿欒!");
/*     */     }
/* 139 */     ae02.setAae016(busLogDTO.getAae016());
/*     */     
/* 141 */     if (busLogDTO.getAae002() != null) {
/* 142 */       ae02.setAae284(busLogDTO.getAae284());
/*     */     } else {
/* 144 */       ae02.setAae284(getBusinessPeriod(busLogDTO.getBusType()));
/*     */     } 
/*     */     
/* 147 */     ae02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 149 */     ae02.setAae016(busLogDTO.getAae016());
/* 150 */     ae02.setAae218(HBUtil.getSysdate());
/*     */     
/* 152 */     HBUtil.getHBSession().update(ae02);
/*     */ 
/*     */     
/* 155 */     List<Aa50> listAa50 = getBusEventInfo(busLogDTO.getAaz002());
/* 156 */     for (int i = 0; i < listAa50.size(); i++) {
/* 157 */       ((Aa50)listAa50.get(i)).setAae016(busLogDTO.getAae016());
/* 158 */       ((Aa50)listAa50.get(i)).setAae014(ae02.getAae014());
/* 159 */       ((Aa50)listAa50.get(i)).setAae015(HBUtil.getSysdate());
/*     */       
/* 161 */       HBUtil.getHBSession().update(listAa50.get(i));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final Long initializeBusEvent(Long aaz002, String aaz309) throws AppException {
/* 173 */     BusinessEventDTO busEveDTO = new BusinessEventDTO();
/* 174 */     busEveDTO.setAaz002(aaz002);
/* 175 */     busEveDTO.setAaz309(aaz309);
/* 176 */     return initializeBusEvent(busEveDTO);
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
/*     */   public static final Long initializeBusEvent(BusinessEventDTO busEveDTO) throws AppException {
/* 190 */     Aa50 aa50 = new Aa50();
/*     */     
/* 192 */     if (busEveDTO.getAaz002() == null) {
/* 193 */       throw new AppException("涓氬姟鏃ュ織ID閿欒!");
/*     */     }
/* 195 */     aa50.setAaz002(busEveDTO.getAaz002());
/*     */     
/* 197 */     if (busEveDTO.getAaz309() == null) {
/* 198 */       throw new AppException("浜嬩欢绫诲瀷閿欒!");
/*     */     }
/* 200 */     aa50.setAaz309(busEveDTO.getAaz309());
/*     */ 
/*     */     
/* 203 */     aa50.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/*     */     
/* 205 */     aa50.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 207 */     aa50.setAae036(HBUtil.getSysdate());
/* 208 */     aa50.setAae016("0");
/*     */     
/* 210 */     HBUtil.getHBSession().save(aa50);
/* 211 */     return aa50.getAaz308();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void auditBusEvent(Long aaz308, String aae016) throws AppException {
/* 221 */     BusinessEventDTO busEveDTO = new BusinessEventDTO();
/* 222 */     busEveDTO.setAaz308(aaz308);
/* 223 */     busEveDTO.setAae016(aae016);
/* 224 */     auditBusEvent(busEveDTO);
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
/*     */   public static final void auditBusEvent(BusinessEventDTO busEveDTO) throws AppException {
/* 239 */     if (busEveDTO.getAaz308() == null) {
/* 240 */       throw new AppException("涓氬姟浜嬩欢ID閿欒!");
/*     */     }
/* 242 */     Aa50 aa50 = (Aa50)HBUtil.getHBSession().load(Aa50.class, busEveDTO.getAaz308());
/*     */ 
/*     */     
/* 245 */     if (busEveDTO.getAae016() == null) {
/* 246 */       throw new AppException("澶嶆牳鏍囧織閿欒!");
/*     */     }
/* 248 */     aa50.setAae016(busEveDTO.getAae016());
/*     */ 
/*     */     
/* 251 */     aa50.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 252 */     aa50.setAae015(HBUtil.getSysdate());
/*     */ 
/*     */     
/* 255 */     HBUtil.getHBSession().update(aa50);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final List<Aa50> getBusEventInfo(Long aaz002) throws AppException {
/* 266 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 where aaz002 =:aaz002");
/* 267 */     query.setLong("aaz002", aaz002.longValue());
/* 268 */     List<Aa50> listAa50 = query.list();
/* 269 */     if (listAa50.size() <= 0) {
/* 270 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 272 */     return listAa50;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void eventAudit(Long aaz002, IEventAudit iEventAudit) throws AppException {
/* 283 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 284 */     query.setLong("aaz002", aaz002.longValue());
/* 285 */     List<Aa50> listAa50 = query.list();
/* 286 */     if (listAa50.size() <= 0) {
/* 287 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 289 */     for (int i = 0; i < listAa50.size(); i++) {
/* 290 */       Aa50 aa50 = listAa50.get(i);
/* 291 */       iEventAudit.eventAudit(aa50.getAaz308(), aa50.getAaz309());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\BusinessLogBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
