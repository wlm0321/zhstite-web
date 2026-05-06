<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>个人应征明细</title>
<script type="text/javascript" src="getOrgCollectInfoByEaz058Stub.js"></script>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:editgrid  property="grid3" topBarId="myToolBar" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="784" height="388" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	    <odin:gridDataCol name="aac003"/>	
	    <odin:gridDataCol name="aab001"/>
	    <odin:gridDataCol name="aab004"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae023"/>
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	  	<odin:gridDataCol name="aae029" isLast="true"/>	  	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="80" hidden="true"/>
    	<odin:gridColumn  header="姓名" dataIndex="aac003" width="80" />
    	<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" />
    	<odin:gridColumn  header="单位名称" dataIndex="aab004" width="130" />
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="80"/>
		<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="80"/>
		<odin:gridColumn  header="应缴类型" dataIndex="aaa115" editor="select" codeType="AAA115" edited="false" width="80"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" width="80"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="120"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
	  	<odin:gridColumn  header="个人应缴划账户金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="财政划拨金额" dataIndex="aae024" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
	  	<odin:gridColumn  header="财政划拨划账户金额" dataIndex="aae025" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026"  countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="其他来源二应缴金额" dataIndex="aae028" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" />
	  	<odin:gridColumn  header="其他来源二划账金额" dataIndex="aae029" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="人员应征明细导出" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="eaz058" />
<odin:hidden property="ead001" />
<odin:hidden property="aab001"/>
<odin:hidden property="eaz035"/>
<script>
	Ext.onReady(function(){
	    document.all.ead001.value='<%=request.getParameter("ead001") %>';
	    document.all.eaz058.value='<%=request.getParameter("eaz058") %>';
	    document.all.aab001.value='<%=request.getParameter("aab001") %>';
	    document.all.eaz035.value='<%=request.getParameter("eaz035") %>';
	    var eaz058=document.all.eaz058.value;
	    var ead001=document.all.ead001.value;
	    var eaz035=document.all.eaz035.value;
	    
        if((ead001!="null"&&ead001!="")||(eaz058!="null"&&eaz058!="")){
	        getOrgCollectInfoByEaz058(eaz058,ead001,eaz035,getOrgCollectInfoByEaz058Success,failfun);	
	    }	
	});
    //////////////////////获取应征明细回调成功///////////////////////////////////////
    function getOrgCollectInfoByEaz058Success(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;	
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;	
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[i].data.aae028=response.data.ac43Lst[i].aae028;
            collectData[i].data.aae029=response.data.ac43Lst[i].aae029;
            collectData[i].data.aac003=response.data.ac43Lst[i].aac003;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);      	
    }
    ///////////////////////回调失败//////////////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    }
         //////////////////盘片导出//////////////////////////////// 
   var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
	function expExcelData()
	{
		var eaz058=document.all.eaz058.value;
		var aab001=document.all.aab001.value;
		fileNameSim="("+aab001+")";
     	sheetNameSim="("+aab001+")";
		if(eaz058!=null&&eaz058!='')
     	{
     		querySQLSim="select a.eac001 "+'"人员编码"'+",a.aac003 "+'"姓名"'+",a.aae135 "+'"身份证号"'+",d.aab001 "+'"单位编码"'+",c.aab004 "+'"单位名称",'+
       		" sbp_public.f_Get_Codeview('AAE140',b.aae140) "+'"险种"'+",sbp_public.f_Get_Codeview('EZD001',b.ezd001) "+'"特殊标志",'+
       		" sbp_public.f_Get_Codeview('AAA115',b.aaa115) "+'"应缴类型"'+",b.aae002 "+'"业务期"'+",b.aae003 "+'"应缴年月"'+",b.aic020 "+'"缴费基数",'+
       		" b.eac003 "+'"缴费月数"'+",b.aae058 "+'"总金额"'+",b.aae020 "+'"单位应缴金额"'+",b.aae022 "+'"个人应缴金额"' +
			" from Ac01 a,Ac43 b,Ae10 c,Ab01 d "+
			" where a.aac001=b.aac001 and b.aaz001=c.aaz001 and c.aaz001=d.aaz001 and b.eaz035>0 and b.eaz058= " +eaz058+
			" order by a.eac001 desc";
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

