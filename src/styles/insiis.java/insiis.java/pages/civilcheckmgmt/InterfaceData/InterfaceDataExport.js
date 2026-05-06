var fileNameSim = "接口数据导出";
var sheetNameSim ="接口数据导出";
var querySQLSim = "";
var filter="(select username from sysuser where userid in (Select distinct a.userid From Sysuserarearef a,"
               + "(select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030') "
               + " and aae100 = '1' ) t start with  t.aaa102 In " 
               + "(Select areaid From Sysuserarearef Where " 
               + " userid ='"+userid+"')"
               + " connect by prior t.aaa102 = t.aaa105) b "
               + " where a.aaa100=b.aaa100 and a.areaid=b.aaa102))";
function doClear(){
	odin.reset();
}
function doQuery(){
	doQueryBank();
	doQueryHousing();
	doQueLandTax();
	doQueryCar();
}
function doQueryBank(){
	var sql="select a.* from (select m.eab009 eab009,m.eab030 eab030,n.hkc001 hkc001,  m.aac001 aac001s,  m.aac003 aac003s,  m.aae135 aae135s,m.hkc142 hkc142, n.aac001 aac001b, " +
			"n.aac003 aac003b,  n.aae135 aae135b, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) aae217,m.aae010,m.hkc200,m.aae008 from (select a.aac001, a.hkc001, b.aac003, b.aae135,c.hkc142, c.eab009, " +
			"c.eab030,c.aae010,c.hkc200,(select eaz073 from ab52 where aae008 = c.aae008) aae008 from hk25 a, ac01 b, hk01 c where a.aac001 = b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 " +
			"= '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in ('6d08b47e354ade2512c25bd46888017c'," +
            "'228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa','60cba30300e5b6e349e2323250338189')) m, " +
			"(select a.hkc001, c.aac003, c.aae135, c.aac001 from hk01 a, hk02 b, ac01 c where a.hkc001 = b.hkc001 " +
			" and b.aac001 = c.aac001  and not exists (select 1 from hk29 d, hk30 f where d.hkc198 = f.hkc198 and " +
			"b.aac001 = f.aac001 and a.hkc001 = d.hkc001 and f.hkc199 = '6')) n, hk25 o where m.hkc001 = n.hkc001 " +
			"and m.hkc001=o.hkc001   and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter+" order by eab009,eab030) a where substr(a.aae217,0,7) = to_char(sysdate,'yyyy-mm')";	
			//odin.alert(sql);
	  odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}
function doQueryHousing(){
	var sql="select a.* from (select m.eab009 eab009,m.eab030 eab030,n.hkc001 hkc001,  m.aac001 aac001s,  m.aac003 aac003s,  m.aae135 aae135s,m.hkc142 hkc142, n.aac001 aac001b, " +
			"n.aac003 aac003b,  n.aae135 aae135b, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) aae217 from (select a.aac001, a.hkc001, b.aac003, b.aae135,c.hkc142, c.eab009, " +
			"c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 = b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 " +
			"= '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in ('6d08b47e354ade2512c25bd46888017c'," +
            "'228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa','60cba30300e5b6e349e2323250338189')) m, " +
			"(select a.hkc001, c.aac003, c.aae135, c.aac001 from hk01 a, hk02 b, ac01 c where a.hkc001 = b.hkc001 " +
			" and b.aac001 = c.aac001  and not exists (select 1 from hk29 d, hk30 f where d.hkc198 = f.hkc198 and " +
			"b.aac001 = f.aac001 and a.hkc001 = d.hkc001 and f.hkc199 = '3')) n, hk25 o where m.hkc001 = n.hkc001 " +
			"and m.hkc001=o.hkc001   and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter+" order by eab009,eab030) a where substr(a.aae217,0,7) = to_char(sysdate,'yyyy-mm')";	
			//odin.alert(sql);
	  odin.loadPageGridWithQueryParams("grid2",{querySQL:sql,sqlType:"SQL"});
}
function doQueryCar(){
	var sql="select a.* from (select m.eab009 eab009,m.eab030 eab030,n.hkc001 hkc001,  m.aac001 aac001s,  m.aac003 aac003s,  m.aae135 aae135s,m.hkc142 hkc142, n.aac001 aac001b, " +
			"n.aac003 aac003b,  n.aae135 aae135b, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) aae217 from (select a.aac001, a.hkc001, b.aac003, b.aae135,c.hkc142, c.eab009, " +
			"c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 = b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 " +
			"= '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in ('6d08b47e354ade2512c25bd46888017c'," +
            "'228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa','60cba30300e5b6e349e2323250338189')) m, " +
			"(select a.hkc001, c.aac003, c.aae135, c.aac001 from hk01 a, hk02 b, ac01 c where a.hkc001 = b.hkc001 " +
			" and b.aac001 = c.aac001  and not exists (select 1 from hk29 d, hk30 f where d.hkc198 = f.hkc198 and " +
			"b.aac001 = f.aac001 and a.hkc001 = d.hkc001 and f.hkc199 = '2')) n, hk25 o where m.hkc001 = n.hkc001 " +
			"and m.hkc001=o.hkc001   and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter+" order by eab009,eab030) a where substr(a.aae217,0,7) = to_char(sysdate,'yyyy-mm')";	
			//odin.alert(sql);
	  odin.loadPageGridWithQueryParams("grid3",{querySQL:sql,sqlType:"SQL"});
}
function doQueLandTax(){
	var sql="select a.* from (select m.eab009 eab009,m.eab030 eab030,n.hkc001 hkc001,  m.aac001 aac001s,  m.aac003 aac003s,  m.aae135 aae135s,m.hkc142 hkc142, n.aac001 aac001b, " +
			"n.aac003 aac003b,  n.aae135 aae135b, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) aae217 from (select a.aac001, a.hkc001, b.aac003, b.aae135,c.hkc142, c.eab009, " +
			"c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 = b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 " +
			"= '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in ('6d08b47e354ade2512c25bd46888017c'," +
            "'228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa','60cba30300e5b6e349e2323250338189')) m, " +
			"(select a.hkc001, c.aac003, c.aae135, c.aac001 from hk01 a, hk02 b, ac01 c where a.hkc001 = b.hkc001 " +
			" and b.aac001 = c.aac001  and not exists (select 1 from hk29 d, hk30 f where d.hkc198 = f.hkc198 and " +
			"b.aac001 = f.aac001 and a.hkc001 = d.hkc001 and f.hkc199 = '7')) n, hk25 o where m.hkc001 = n.hkc001 " +
			"and m.hkc001=o.hkc001   and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter+" order by eab009,eab030) a where substr(a.aae217,0,7) = to_char(sysdate,'yyyy-mm')";	
			//odin.alert(sql);
	  odin.loadPageGridWithQueryParams("grid4",{querySQL:sql,sqlType:"SQL"});
}
function expBank(){

	querySQLSim="select a.* from (select sbp_public.f_Get_Codeview('EAB009',m.eab009) 镇街道, sbp_public.f_Get_Codeview('EAB030',m.eab030)" +
			" 村社区,  m.aac003 户主, m.aae135 户主身份证, sbp_public.f_Get_Codeview('HKC142',m.hkc142) 核对申请类型, n.aac003 家庭成员, n.aae135 成员身份证,(select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) 分流时间, n.aac001 成员编号, n.hkc001 申请编号,m.aae010 低保补助账号,m.hkc200 户名,m.aae008 开户行," +
			"'' 银行反馈姓名, '' 账号卡号,'' 储蓄类别, '' 查询时点账户余额, '' 所有账户存储总额, '' 银行名称,'' 查询起始时间, '' 查询中止时间 " +
			"from (select a.aac001, a.hkc001, b.aac003, b.aae135,c.hkc142, c.eab009, c.eab030,c.aae010,c.hkc200,(select eaz073 from ab52 where aae008 = c.aae008) aae008 from hk25 a, ac01 b, hk01 c where a.aac001 " +
			"= b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 = '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in "+
			"('6d08b47e354ade2512c25bd46888017c','228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa',"+
			"'60cba30300e5b6e349e2323250338189')) m, (select a.hkc001, c.aae135, c.aac001,c.aac003  from hk01 a, hk02 b, ac01 c " +
			"where a.hkc001 = b.hkc001 and b.aac001 = c.aac001 and not exists (select 1 from hk29 d, hk30 f  where d.hkc198 = " +
			"f.hkc198  and b.aac001 = f.aac001  and a.hkc001 = d.hkc001  and f.hkc199 = '6')) n,  hk25 o where m.hkc001 = n.hkc001" +
			" and m.hkc001 = o.hkc001  and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter
			+" order by eab009,eab030) a where substr(a.分流时间,0,7) = to_char(sysdate,'yyyy-mm')";
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expHousing(){
	querySQLSim="select a.* from (select sbp_public.f_Get_Codeview('EAB009',m.eab009) 镇街道, sbp_public.f_Get_Codeview('EAB030',m.eab030)" +
      " 村社区,  m.aac003 户主, m.aae135 户主身份证, sbp_public.f_Get_Codeview('HKC142',m.hkc142) 核对申请类型, n.aac003 家庭成员, n.aae135 成员身份证, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) 分流时间, n.aac001 成员编号, n.hkc001 申请编号," +
      "'' 房产证编号, '' 房屋坐落地址,'' 房屋类型, '' 房屋产权类型, '' 房屋建筑面积, '' 是否居住类房产,'' 房屋权利人共有人,'' 查询起始时间, '' 查询中止时间 " +
      "from (select a.aac001, a.hkc001, b.aac003, b.aae135, c.hkc142, c.eab009, c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 " +
      "= b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 = '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in "+
	  "('6d08b47e354ade2512c25bd46888017c','228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa',"+
	  "'60cba30300e5b6e349e2323250338189')) m, (select a.hkc001, c.aae135, c.aac001,c.aac003  from hk01 a, hk02 b, ac01 c " +
      "where a.hkc001 = b.hkc001 and b.aac001 = c.aac001 and not exists (select 1 from hk29 d, hk30 f  where d.hkc198 = " +
      "f.hkc198  and b.aac001 = f.aac001  and a.hkc001 = d.hkc001  and f.hkc199 = '6')) n,  hk25 o where m.hkc001 = n.hkc001" +
      " and m.hkc001 = o.hkc001  and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter
      +" order by eab009,eab030) a where substr(a.分流时间,0,7) = to_char(sysdate,'yyyy-mm')";
      odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expCar(){
	querySQLSim="select a.* from (select sbp_public.f_Get_Codeview('EAB009',m.eab009) 镇街道, sbp_public.f_Get_Codeview('EAB030',m.eab030)" +
      " 村社区,  m.aac003 户主, m.aae135 户主身份证, sbp_public.f_Get_Codeview('HKC142',m.hkc142) 核对申请类型, n.aac003 家庭成员, n.aae135 成员身份证, (select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) 分流时间, n.aac001 成员编号, n.hkc001 申请编号," +
      "'' 车辆所有人, '' 牌照种类,'' 车牌号码, '' 住房地址, '' 车辆类型, '' 车辆型号,''车辆品牌,''使用性质,'' 性质,'' 初次登记日期,'' 查询起始时间," +
      "'' 所有人变更情况,'' 返回日期,'' 检验有效日期,'' 查询起始时间, '' 查询终止时间 " +
      "from (select a.aac001, a.hkc001, b.aac003, b.aae135, c.hkc142, c.eab009, c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 " +
      "= b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 = '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in "+
	  "('6d08b47e354ade2512c25bd46888017c','228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa',"+
	  "'60cba30300e5b6e349e2323250338189')) m, (select a.hkc001, c.aae135, c.aac001,c.aac003  from hk01 a, hk02 b, ac01 c " +
      "where a.hkc001 = b.hkc001 and b.aac001 = c.aac001 and not exists (select 1 from hk29 d, hk30 f  where d.hkc198 = " +
      "f.hkc198  and b.aac001 = f.aac001  and a.hkc001 = d.hkc001  and f.hkc199 = '6')) n,  hk25 o where m.hkc001 = n.hkc001" +
      " and m.hkc001 = o.hkc001  and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter
      +" order by eab009,eab030) a where substr(a.分流时间,0,7) = to_char(sysdate,'yyyy-mm')";
      odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expLandTax(){
	querySQLSim="select a.* from (select sbp_public.f_Get_Codeview('EAB009',m.eab009) 镇街道, sbp_public.f_Get_Codeview('EAB030',m.eab030)" +
      " 村社区,  m.aac003 户主, m.aae135 户主身份证, sbp_public.f_Get_Codeview('HKC142',m.hkc142) 核对申请类型, n.aac003 家庭成员, n.aae135 成员身份证,(select to_char(max(aae217), 'yyyy-MM-dd')" +
            " from hk25 where functionid = '6d08b47e354ade2512c25bd46888017c' and hkc001 = n.hkc001) 分流时间, n.aac001 成员编号, n.hkc001 申请编号, " +
      "'' 纳税人姓名, '' 纳税人企业名称,'' 征税税务机构名称, '' 纳税人企业注册地址, '' 纳税人企业经营地址, '' 纳税人企业联系电话,'' 收入年月," +
      "'' 税种,'' 税目,'' 收入,'' 税额,'' 查询起始时间, '' 查询终止时间 " +
      "from (select a.aac001, a.hkc001, b.aac003, b.aae135, c.hkc142, c.eab009, c.eab030 from hk25 a, ac01 b, hk01 c where a.aac001 " +
      "= b.aac001 and a.hkc001 = c.hkc001 and a.hkc184 = '1' and a.hkc313 = '0' and a.hkc312 = '1' and functionid in "+
	  "('6d08b47e354ade2512c25bd46888017c','228d3dd0ac2695685cfe017e56906bc3','61c673b0e672495d1e81f8a01d2199fa',"+
	  "'60cba30300e5b6e349e2323250338189')) m, (select a.hkc001, c.aae135, c.aac001,c.aac003  from hk01 a, hk02 b, ac01 c " +
      "where a.hkc001 = b.hkc001 and b.aac001 = c.aac001 and not exists (select 1 from hk29 d, hk30 f  where d.hkc198 = " +
      "f.hkc198  and b.aac001 = f.aac001  and a.hkc001 = d.hkc001  and f.hkc199 = '6')) n,  hk25 o where m.hkc001 = n.hkc001" +
      " and m.hkc001 = o.hkc001  and o.functionid = '58a58c619cb49c2e657e2797fe1fce18' and o.aae011 in"+filter
      +" order by eab009,eab030) a where substr(a.分流时间,0,7) = to_char(sysdate,'yyyy-mm')";
    //  odin.alert(querySQLSim);
      odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

