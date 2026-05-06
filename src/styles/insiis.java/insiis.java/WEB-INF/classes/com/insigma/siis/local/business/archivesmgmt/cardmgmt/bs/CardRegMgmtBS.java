/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardRegMgmtDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac88;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac89;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class CardRegMgmtBS
/*     */   implements IEvent
/*     */ {
/*     */   private CardRegMgmtDTO cardRegMgmtDto;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*     */     try {
/*  49 */       aaz308 = BusinessLogBS.initializeBusEvent(this.cardRegMgmtDto.getAaz002(), "AC89");
/*  50 */     } catch (Exception e) {
/*  51 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  53 */     SysCal cal = new SysCal();
/*  54 */     Long aae002 = cal.getOpym();
/*  55 */     Ac89 ac89 = new Ac89();
/*  56 */     ac89.setAaa121(this.cardRegMgmtDto.getAaa121());
/*  57 */     ac89.setAaz002(this.cardRegMgmtDto.getAaz002());
/*  58 */     ac89.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  59 */     ac89.setAae013(this.cardRegMgmtDto.getAae013());
/*  60 */     ac89.setAae036(HBUtil.getSysdate());
/*  61 */     ac89.setAaz308(aaz308);
/*  62 */     ac89.setEaz042(this.cardRegMgmtDto.getEaz042());
/*  63 */     ac89.setEaz121(this.cardRegMgmtDto.getEaz121());
/*  64 */     ac89.setAae002(aae002);
/*  65 */     sess.save(ac89);
/*     */     
/*  67 */     return null;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  73 */     Ac88 ac88 = new Ac88();
/*     */     
/*  75 */     BeanUtil.propertyCopy(this.cardRegMgmtDto, ac88);
/*  76 */     sess.save(ac88);
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  82 */     Ac89 ac89 = (Ac89)sess.load(Ac89.class, aaz308);
/*  83 */     this.cardRegMgmtDto = new CardRegMgmtDTO();
/*  84 */     BeanUtil.propertyCopy(ac89, this.cardRegMgmtDto);
/*     */   }
/*     */ 
/*     */   
/*     */   public CardRegMgmtDTO initQuery() {
/*  89 */     HBSession sess = HBUtil.getHBSession();
/*  90 */     CardRegMgmtDTO dto = new CardRegMgmtDTO();
/*     */     
/*  92 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select count(1) as lxzks from Ac97 where eac052='1'");
/*  93 */     List<E> list = sQLQuery1.list();
/*  94 */     Long lxzks = Long.valueOf(list.get(0).toString());
/*  95 */     dto.setEaz042_1(lxzks);
/*     */     
/*  97 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select count(1) as ksplzk from Acc3 where eac052='1'");
/*  98 */     List<E> list1 = sQLQuery2.list();
/*  99 */     Long ksplzk = Long.valueOf(list1.get(0).toString());
/* 100 */     dto.setEaz042_2(ksplzk);
/*     */     
/* 102 */     SQLQuery sQLQuery3 = sess.createSQLQuery("select count(1) as ksplzk from Acc2 where eaz117='2'");
/*     */     
/* 104 */     List<E> list2 = sQLQuery3.list();
/* 105 */     Long yffk = Long.valueOf(list2.get(0).toString());
/* 106 */     dto.setEaz042_3(yffk);
/*     */     
/* 108 */     Long cpkcus = Long.valueOf(lxzks.longValue() + ksplzk.longValue() - yffk.longValue());
/* 109 */     dto.setEaz042_10(cpkcus);
/*     */     
/* 111 */     SQLQuery sQLQuery4 = sess.createSQLQuery("select nvl(sum(eaz042),0) as fkdjs from ac88 where aaa121='A20091'");
/* 112 */     List<E> list3 = sQLQuery4.list();
/* 113 */     Long fkdjs = Long.valueOf(list3.get(0).toString());
/* 114 */     dto.setEaz042_4(fkdjs);
/*     */     
/* 116 */     SQLQuery sQLQuery5 = sess.createSQLQuery("select nvl(sum(eaz042),0) as thksfk from ac88 where aaa121='A20091' and eaz121='1'");
/* 117 */     List<E> list4 = sQLQuery5.list();
/* 118 */     Long thksfk = Long.valueOf(list4.get(0).toString());
/* 119 */     dto.setEaz042_5(thksfk);
/*     */     
/* 121 */     SQLQuery sQLQuery6 = sess.createSQLQuery("select nvl(sum(eaz042),0) as xffk from ac88 where aaa121='A20092'");
/* 122 */     List<E> list5 = sQLQuery6.list();
/* 123 */     Long xffk = Long.valueOf(list5.get(0).toString());
/* 124 */     dto.setEaz042_6(xffk);
/*     */     
/* 126 */     Long fkyl = Long.valueOf(fkdjs.longValue() - thksfk.longValue() - xffk.longValue());
/* 127 */     dto.setEaz042_11(fkyl);
/*     */     
/* 129 */     SQLQuery sQLQuery7 = sess.createSQLQuery("select nvl(sum(eaz042),0) as kkrks from ac88 where aaa121='A20093'");
/* 130 */     List<E> list6 = sQLQuery7.list();
/* 131 */     Long kkrks = Long.valueOf(list6.get(0).toString());
/* 132 */     dto.setEaz042_7(kkrks);
/*     */     
/* 134 */     SQLQuery sQLQuery8 = sess.createSQLQuery("select nvl(sum(eaz042),0) as zkfks from ac88 where aaa121='A20091' and eaz121<>'3'");
/* 135 */     List<E> list7 = sQLQuery8.list();
/* 136 */     Long zkfks = Long.valueOf(list7.get(0).toString());
/* 137 */     dto.setEaz042_9(zkfks);
/*     */     
/* 139 */     dto.setEaz042_8(lxzks);
/*     */ 
/*     */     
/* 142 */     Long kkcus = Long.valueOf(kkrks.longValue() - lxzks.longValue() - zkfks.longValue());
/* 143 */     dto.setEaz042_12(kkcus);
/*     */ 
/*     */ 
/*     */     
/* 147 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CardRegMgmtDTO getCardRegMgmtDto() {
/* 154 */     return this.cardRegMgmtDto;
/*     */   }
/*     */   
/*     */   public void setCardRegMgmtDto(CardRegMgmtDTO cardRegMgmtDto) {
/* 158 */     this.cardRegMgmtDto = cardRegMgmtDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\CardRegMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
