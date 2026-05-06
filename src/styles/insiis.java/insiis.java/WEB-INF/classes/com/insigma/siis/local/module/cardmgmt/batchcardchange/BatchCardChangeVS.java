/*     */ package WEB.com.insigma.siis.local.module.cardmgmt.batchcardchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.BatchCardInfoSaveBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegDTO;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchCardChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public PageQueryData getNewCardInfoByAaz001(Long aaz001, int start, int limit) throws AppException {
/*  30 */     SearchDTO searchDTO = new SearchDTO();
/*  31 */     searchDTO.setStart(start);
/*  32 */     searchDTO.setLimit(limit);
/*  33 */     String sql = null;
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
/*     */ 
/*     */ 
/*     */     
/*  64 */     sql = "Select d.Eac001,d.aac001,d.Aae135,d.Aac003,d.Aac004,e.Eac051,(Select Eab001 From Ab01 Where Aaz001 =" + aaz001 + ") Eab001," + 
/*  65 */       "(Select Aae044 From Ae10 Where Aaz001 =" + aaz001 + ") Aae044 From (Select /*+rule*/ Distinct b.Aac001 From Ac20 a, Ac01 b, Ac02 c " + 
/*  66 */       "Where a.Aac001 = b.Aac001 And a.Aaz159 = c.Aaz159 And a.Aaz001 =" + aaz001 + " And (c.Eac070 = '0' Or c.Eac070 Is Null) And c.Aac008 = '1' And c.Aae140 In ('10', '20', '11')" + 
/*  67 */       " And a.Aac031 = '1') a,Ac01 d,Ac90 e Where a.Aac001 = d.Aac001 And e.Aac001 = a.Aac001 And e.eac054 In('0','1')";
/*  68 */     CommQueryBS commBs = new CommQueryBS();
/*  69 */     return commBs.query(sql.toString(), "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardRegDTO> getPersonCardInfo(Long aac001) throws AppException {
/*  79 */     CardInfoBS bs = new CardInfoBS();
/*  80 */     List<CardRegDTO> cardDtoLst = bs.getPersonCardForMadeInfo(aac001);
/*  81 */     return cardDtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(CardDTO dto) throws AppException {
/*  90 */     String eac109 = HBUtil.getSequence("SQ_EAC109");
/*  91 */     BatchCardInfoSaveBS bs = new BatchCardInfoSaveBS();
/*  92 */     CardInfoBS cardinfobs = new CardInfoBS();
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
/* 110 */     if (dto.getAac001() == null && dto.getAaz001() != null) {
/* 111 */       List<CardRegDTO> orgPersonCardList = cardinfobs.getOrgPersonCardForMadeInfo(dto.getAaz001());
/* 112 */       for (int i = 0; i < orgPersonCardList.size(); i++) {
/* 113 */         CardRegDTO orgPersoncardto = new CardRegDTO();
/* 114 */         orgPersoncardto = orgPersonCardList.get(i);
/* 115 */         CardDTO cardDto = new CardDTO();
/* 116 */         CopyIgnoreProperty.copy(orgPersoncardto, cardDto);
/* 117 */         cardDto.setEac109(Long.valueOf(eac109));
/* 118 */         cardDto.setAae036((new SysCal()).getSysdate());
/* 119 */         cardDto.setAae011(
/* 120 */             SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 121 */         cardDto.setEac052("0");
/* 122 */         cardDto.setEaz118("1");
/* 123 */         bs.setMadeCardInfoDto(cardDto);
/* 124 */         bs.save();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\batchcardchange\BatchCardChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
