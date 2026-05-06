/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.MessageInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica8;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class DeadBenefitBatchPauseBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private MessageInfoDTO dto;
/*     */   
/*     */   public List<MessageInfoDTO> checkAccountInfoIsRight(List<MessageInfoDTO> items, String param1) throws AppException {
/*  55 */     HBSession session = HBUtil.getHBSession();
/*  56 */     List<MessageInfoDTO> list = new ArrayList<MessageInfoDTO>();
/*  57 */     for (MessageInfoDTO dto : items) {
/*  58 */       if (dto.getAae135() != null && !dto.getAae135().equals("")) {
/*  59 */         String aae135 = null;
/*  60 */         if (dto.getAae135().length() != 18) {
/*  61 */           IdCardManageBS bs = new IdCardManageBS();
/*  62 */           aae135 = bs.checkIdCard(dto.getAae135());
/*     */         } 
/*  64 */         String hql = "from Ac01 a where  a.aae135=:aae135";
/*  65 */         Query query = session.createQuery(hql);
/*  66 */         query.setString("aae135", dto.getAae135());
/*  67 */         List<Ac01> list_ac01 = query.list();
/*  68 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/*  69 */           dto.setFlag("0");
/*  70 */           dto.setErrorMessage("绯荤粺涓棤璇ヤ汉鍛樹俊鎭?);
/*  71 */           list.add(dto); continue;
/*  72 */         }  if (list_ac01.size() > 1) {
/*  73 */           dto.setFlag("0");
/*  74 */           dto.setErrorMessage("绯荤粺涓瓨鍦ㄥ鏉¤浜哄憳淇℃伅");
/*  75 */           list.add(dto);
/*     */           continue;
/*     */         } 
/*  78 */         Ac01 ac01 = list_ac01.get(0);
/*  79 */         dto.setAac001(ac01.getAac001());
/*  80 */         dto.setEac001(ac01.getEac001());
/*     */         
/*  82 */         String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003  in  ('10','13','16','11','50','90','91','92','93') and a.aae116='0'";
/*  83 */         Query query_ac60 = session.createQuery(hql_ac60);
/*  84 */         query_ac60.setLong("aac001", dto.getAac001().longValue());
/*  85 */         List<Ac60> list_ac60 = query_ac60.list();
/*  86 */         if (list_ac60.isEmpty()) {
/*  87 */           dto.setFlag("0");
/*  88 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ淇℃伅涓嶅瓨鍦?鎴栦笉鏄甯稿彂鏀剧姸鎬?);
/*  89 */           list.add(dto); continue;
/*  90 */         }  if (list_ac60.size() > 1) {
/*  91 */           dto.setFlag("0");
/*  92 */           dto.setErrorMessage("寰呴亣鍙戞斁妗ｆ瀛樺湪澶氭潯淇℃伅");
/*  93 */           list.add(dto); continue;
/*     */         } 
/*  95 */         Ac60 ac60 = list_ac60.get(0);
/*  96 */         dto.setEae007(ac60.getEae007());
/*  97 */         dto.setEae003(ac60.getId().getEae003());
/*  98 */         dto.setAae116(ac60.getAae116());
/*  99 */         dto.setStreet(ac60.getEab009());
/* 100 */         dto.setAddress(ac60.getAae006());
/* 101 */         dto.setEae007(ac60.getEae007());
/* 102 */         dto.setNum(((Ac01)list_ac01.get(0)).getEac001());
/* 103 */         dto.setName(((Ac01)list_ac01.get(0)).getAac003());
/* 104 */         dto.setId(((Ac01)list_ac01.get(0)).getAae135());
/* 105 */         dto.setTel(ac60.getAae005());
/*     */         
/* 107 */         CommonQueryBS query1 = new CommonQueryBS();
/* 108 */         query1.setConnection(session.connection());
/* 109 */         query1.setQuerySQL("select a.aab001,b.aab004  from ab01 a,ae10 b where a.aaz001=b.aaz001 and a.aaz001= " + ac60.getAaz001());
/* 110 */         Vector<?> vector = query1.query();
/* 111 */         Iterator<?> iterator = vector.iterator();
/* 112 */         while (iterator.hasNext()) {
/* 113 */           HashMap tmp = (HashMap)iterator.next();
/* 114 */           if (tmp.containsKey("aab001"))
/* 115 */             dto.setAab001(String.valueOf(tmp.get("aab001"))); 
/* 116 */           if (tmp.containsKey("aab004"))
/* 117 */             dto.setCompany(String.valueOf(tmp.get("aab004"))); 
/*     */         } 
/* 119 */         dto.setFlag("1");
/* 120 */         list.add(dto);
/*     */         
/*     */         continue;
/*     */       } 
/* 124 */       dto.setFlag("0");
/* 125 */       dto.setErrorMessage("瀵煎叆鏁版嵁鎻愪緵韬唤璇佷负绌?);
/* 126 */       list.add(dto);
/*     */     } 
/*     */     
/* 129 */     return list;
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
/*     */   public MessageInfoDTO queryBenefitDetail(Long aac001, String param1) throws AppException {
/* 142 */     String temp = null;
/* 143 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/* 144 */       temp = "('10','13','16')";
/* 145 */     } else if (param1.equals("RTTRMT_CALC_GOV")) {
/* 146 */       temp = "('11')";
/* 147 */     } else if (param1.equals("RTTRMT_CALC_UNE")) {
/* 148 */       temp = "('50')";
/*     */     } else {
/* 150 */       throw new AppException("妯″潡鍙傛暟閰嶇疆閿欒锛?);
/*     */     } 
/*     */     
/* 153 */     HBSession session = HBUtil.getHBSession();
/* 154 */     String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in " + temp + " and a.aae116='0'";
/* 155 */     Query query_ac60 = session.createQuery(hql_ac60);
/* 156 */     query_ac60.setLong("aac001", aac001.longValue());
/* 157 */     Ac60 ac60 = (Ac60)query_ac60.uniqueResult();
/* 158 */     MessageInfoDTO dto = new MessageInfoDTO();
/* 159 */     dto.setEae003(ac60.getId().getEae003());
/* 160 */     dto.setAaz001(ac60.getAaz001());
/* 161 */     dto.setAaz159(ac60.getAaz159());
/* 162 */     return dto;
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
/*     */   
/*     */   public Object save() throws AppException {
/* 176 */     HBSession session = HBUtil.getHBSession();
/* 177 */     Ica8 ica8 = new Ica8();
/* 178 */     BeanUtil.propertyCopy(this.dto, ica8);
/* 179 */     session.save(ica8);
/* 180 */     session.flush();
/* 181 */     return null;
/*     */   }
/*     */   
/*     */   public MessageInfoDTO getDto() {
/* 185 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(MessageInfoDTO dto) {
/* 189 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\DeadBenefitBatchPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
