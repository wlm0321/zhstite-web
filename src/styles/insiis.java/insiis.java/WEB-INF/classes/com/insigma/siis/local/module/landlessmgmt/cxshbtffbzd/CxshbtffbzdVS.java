/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.cxshbtffbzd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.ICN20;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.CxshbtffbzdDTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmPrintDTO;
/*     */ import java.util.Date;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CxshbtffbzdVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public CxshbtffbzdDTO getPersonJbInfo(Long aac001) throws AppException {
/*  31 */     CxshbtffbzdBS bs = new CxshbtffbzdBS();
/*  32 */     CxshbtffbzdDTO dto = new CxshbtffbzdDTO();
/*  33 */     dto = bs.getPersonInfo(aac001);
/*  34 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitConfirmPrintDTO save(CxshbtffbzdDTO dto) throws Exception {
/*  41 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  42 */     BenefitConfirmPrintDTO bcpdto = new BenefitConfirmPrintDTO();
/*  43 */     logDto.setAaa121("A20998");
/*     */     try {
/*  45 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20998", "1");
/*  46 */     } catch (Exception e) {
/*  47 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  49 */     dto.setAaz002(this.aaz002);
/*  50 */     CxshbtffbzdBS bs = new CxshbtffbzdBS();
/*  51 */     dto.setAaz002(this.aaz002);
/*  52 */     bs.save(dto);
/*     */ 
/*     */     
/*  55 */     HBSession sess11 = HBUtil.getHBSession();
/*  56 */     SQLQuery sQLQuery = sess11.createSQLQuery(" select a.aac003, (select aaa103  from v_aa10 where aaa100 = 'AAC004' and aaa102 = a.aac004) aac004,  a.aae135, substr(b.bab110, 1, 4) || ' 骞?' || substr(b.bab110, 5, 2) || '鏈?|| substr(b.bab110, 7, 2) || '鏃? bab110,  (select aaa103 from v_aa10  where aaa100 = 'AAB301'  and aaa102 = b.aab301) aab301,  (select aaa103 from (select aaa105||lpad(a.aaa102,3,'0') aaa102,aaa103 from v_aa10 a where aaa100='EAB009') where aaa102=c.aaf013) aaf013,  (select aaa103 from (select b.aaa105||lpad(a.aaa102,6,'0') aaa102,a.aaa103  from v_aa10 a,v_aa10 b where a.aaa100='EAB030' and b.aaa100='EAB009' and a.aaa105=b.aaa102) where aaa102=c.aaf030) aaf030,  (select substr(aae041, 1, 4) || ' 骞?' || substr(aae041, 5, 2) || '鏈? from ac61 where aac001 = a.aac001 and aaa036 = '129996') eae007a,a.aab301||b.bac150||'VII'||b.aac001,  (select aaa103 from v_aa10  where aaa100 = 'AAE008'  and aaa102 = :aae008) aae008,a.aae006,a.aae005  from ac01 a, bc15 b, bb10 c  where a.aac001 = :aac001  and a.aae135 = b.aac147  and c.baz216 = b.baz216");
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
/*  67 */     sQLQuery.setLong("aac001", dto.getAac001().longValue());
/*  68 */     sQLQuery.setString("aae008", dto.getAae008());
/*  69 */     if (sQLQuery.list().get(0) != null && !sQLQuery.list().get(0).equals("")) {
/*  70 */       Object[] obj = sQLQuery.list().get(0);
/*  71 */       if (obj[0] != null)
/*  72 */         bcpdto.setAac003(obj[0].toString()); 
/*  73 */       if (obj[1] != null)
/*  74 */         bcpdto.setAac004(obj[1].toString()); 
/*  75 */       if (obj[2] != null)
/*  76 */         bcpdto.setAac147(obj[2].toString()); 
/*  77 */       if (obj[3] != null)
/*  78 */         bcpdto.setBab110(obj[3].toString()); 
/*  79 */       if (obj[4] != null)
/*  80 */         bcpdto.setBac032(obj[4].toString()); 
/*  81 */       if (obj[5] != null)
/*  82 */         bcpdto.setAaf013(obj[5].toString()); 
/*  83 */       if (obj[6] != null)
/*  84 */         bcpdto.setAaf030(obj[6].toString()); 
/*  85 */       if (obj[7] != null)
/*  86 */         bcpdto.setEae007a(obj[7].toString()); 
/*  87 */       if (obj[8] != null)
/*  88 */         bcpdto.setDjnum(obj[8].toString()); 
/*  89 */       if (obj[9] != null)
/*  90 */         bcpdto.setAae008(obj[9].toString()); 
/*  91 */       if (obj[10] != null)
/*  92 */         bcpdto.setAae006(obj[10].toString()); 
/*  93 */       if (obj[11] != null)
/*  94 */         bcpdto.setAac067(obj[10].toString()); 
/*  95 */       bcpdto.setAae010(dto.getAae010());
/*  96 */       bcpdto.setSfdy("1");
/*  97 */       bcpdto.setEae007a(String.valueOf(dto.getAae041().toString().substring(0, 4)) + " 骞?" + dto.getAae041().toString().substring(5, 6) + " 鏈?);
/*     */       
/*  99 */       sess11.flush();
/* 100 */       ICN20 icn20 = new ICN20();
/* 101 */       icn20.setIcn200(Long.valueOf(HBUtil.getSequence("SQ_ICN200")));
/* 102 */       icn20.setAac001(dto.getAac001());
/* 103 */       icn20.setIcn210("report7");
/* 104 */       icn20.setIcn211(JSONObject.fromObject(bcpdto).toString());
/* 105 */       icn20.setAae036(new Date());
/* 106 */       icn20.setAaa121("A20998");
/* 107 */       sess11.save(icn20);
/*     */     } else {
/* 109 */       bcpdto.setSfdy("0");
/*     */     } 
/*     */ 
/*     */     
/* 113 */     AuditManager.addAudit(this.aaz002);
/* 114 */     return bcpdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*     */     try {
/* 124 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 125 */     } catch (Exception e) {
/* 126 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\cxshbtffbzd\CxshbtffbzdVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
