/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.danweiqingsuan;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DWQSGetInfoDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DanWeiFanHui;
/*    */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DanWeiQingSuanForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DanWeiQingSuanWork;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DanWeiQingSuanVS
/*    */   extends VSSupport
/*    */ {
/*    */   public DWQSGetInfoDTO getInfo(String aab001) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     String sql = " with aa as( select sum(nvl(aae019,0)) zfze,aab001 from JGQSZF where aab001='" + aab001 + "' group by aab001  )," + 
/* 31 */       " bb as( select sum(nvl(aae020,0)) dwyj, sum(nvl(aae022,0)) gryj, sum(nvl(sum_totle,0)) yjze, aab001 from JGQSZJ where " + 
/* 32 */       " aab001='" + aab001 + "'group by aab001) select cc.aab001,dd.aab004,aa.zfze,bb.dwyj,bb.gryj,bb.yjze,(nvl(bb.yjze,0)-nvl(aa.zfze,0))yjzfce" + 
/* 33 */       " from ab01 cc, ae10 dd,aa,bb where cc.aab001=aa.aab001 and cc.aab001=bb.aab001 and cc.aaz001=dd.aaz001" + 
/* 34 */       " and cc.aab001='" + aab001 + "' union select cc.aab001, dd.aab004,aa.zfze, 0 dwyj,0 gryj,0 yjze,(0-nvl(aa.zfze,0))yjzfce" + 
/* 35 */       " from ab01 cc, ae10 dd,aa where cc.aab001=aa.aab001 and aa.aab001 not in(select bb.aab001 from bb)" + 
/* 36 */       " and cc.aaz001=dd.aaz001 and cc.aab001='" + aab001 + "' union select cc.aab001, dd.aab004, 0 zfze, bb.dwyj," + 
/* 37 */       " bb.gryj, bb.yjze, nvl(bb.yjze,0)yjzfce from ab01 cc, ae10 dd,bb where cc.aab001=bb.aab001 and cc.aaz001=dd.aaz001" + 
/* 38 */       " and cc.aab001='" + aab001 + "' and  bb.aab001 not in(select aa.aab001 from aa)";
/* 39 */     List<Object[]> li = sess.createSQLQuery(sql).list();
/* 40 */     if (li.size() == 1) {
/* 41 */       DWQSGetInfoDTO dto = new DWQSGetInfoDTO();
/* 42 */       dto.setAab001(((Object[])li.get(0))[0].toString());
/* 43 */       dto.setAab004(((Object[])li.get(0))[1].toString());
/* 44 */       dto.setZfze(((Object[])li.get(0))[2].toString());
/* 45 */       dto.setDwyj(((Object[])li.get(0))[3].toString());
/* 46 */       dto.setGryj(((Object[])li.get(0))[4].toString());
/* 47 */       dto.setYjze(((Object[])li.get(0))[5].toString());
/* 48 */       dto.setYjzfce(((Object[])li.get(0))[6].toString());
/* 49 */       return dto;
/*    */     } 
/* 51 */     throw new AppException("娌℃湁璇ュ崟浣嶆竻绠楁暟鎹?);
/*    */   }
/*    */   
/*    */   public DanWeiFanHui save(DanWeiQingSuanForm form) throws Exception {
/* 55 */     Long aaz002 = BusinessLogBS.initializeBusLog("A21014", "2");
/* 56 */     Long aae002 = (new SysCal()).getPyym();
/* 57 */     form.setAaz002(aaz002);
/* 58 */     form.setAae002(aae002);
/* 59 */     DanWeiQingSuanWork work = new DanWeiQingSuanWork();
/* 60 */     work.setDto(form);
/* 61 */     DanWeiFanHui fh = new DanWeiFanHui();
/* 62 */     work.save(fh);
/* 63 */     return fh;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\danweiqingsuan\DanWeiQingSuanVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
