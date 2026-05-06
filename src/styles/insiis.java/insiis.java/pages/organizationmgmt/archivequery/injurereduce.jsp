<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="getOrgPersonChangeInfoStub.js"></script>
</head>
<body>
	<odin:toolBar property="myToolBar">
	  <odin:separator />
	   <odin:buttonForToolBar text="盘片导出" handler="exportPerson" isLast="true"></odin:buttonForToolBar> 
	  </odin:toolBar>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050"></odin:gridSelectColJs>
<odin:editgrid property="injurereduce" width="475" height="600" autoFill="false" topBarId="myToolBar" bbarId="pagetoolbar"
				forceNoScroll="false" pageSize="50" url="/common/pageQueryAction.do?method=query" sm="row"
				grouping="true" groupCol="aae140" counting="true" rowDbClick="getChangeInfo">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="eac001" />
        <odin:gridDataCol name="aac003" />
        <odin:gridDataCol name="aae135" />
        <odin:gridDataCol name="aae140" />
        <odin:gridDataCol name="aic020" />
        <odin:gridDataCol name="ezd001" />
        <odin:gridDataCol name="aac050" />
		<odin:gridDataCol name="aae030" />
        <odin:gridDataCol name="operatorname" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn id="yes" header="人员ID" dataIndex="aac001" width="80" hidden="true" edited="false" />
		<odin:gridColumn header="人员编码" width="70"  edited="false" dataIndex="eac001" />
		<odin:gridColumn header="姓名" width="70"  edited="false" dataIndex="aac003" />
		<odin:gridColumn header="证件类型" width="70"  edited="false" dataIndex="aaa029" hidden="true"/>
		<odin:gridColumn header="证件证号" width="130"  edited="false" dataIndex="aae135" />
		<odin:gridColumn header="险种类型" width="60"  edited="false" editor="select" dataIndex="aae140" />
		<odin:gridColumn header="缴费基数" width="60"  edited="false" dataIndex="aic020" />
		<odin:gridColumn header="特殊标志" width="60"  edited="false" dataIndex="ezd001" editor="select"/>
		<odin:gridColumn header="变动类型" width="70"  edited="false" dataIndex="aac050" editor="select"/>
		<odin:gridColumn header="变动时间" width="70"  edited="false" dataIndex="aae030" />
        <odin:gridColumn header="操作员" width="70"  edited="false" dataIndex="operatorname"  isLast="true" />
	</odin:gridColumnModel> 
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
</odin:editgrid> 
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="单位当月减少人员导出" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="aaz001"/>
<odin:hidden property="aab001"/>
</body>
<script>
	Ext.onReady(function(){
		 var aaz001='<%= request.getParameter("aaz001")%>'; 
		 var aab001='<%= request.getParameter("aab001")%>'; 
		 document.all.aaz001.value=aaz001;
		 document.all.aab001.value=aab001;
	   if(aaz001!=null&&aaz001!=""){
	   		var querySQL="select distinct v.aac001,c.eac001,c.aac003,c.aaa029,c.aae135,v.aae140,v.aic020,v.ezd001,e.aaa121,d.aae035,s.operatorname "+
				"from v_ac20 v,aa50 a,ae02 e,ac01 c,sysuser s,ac05 d "+
				"where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.aac031='3' and v.aaz001="+aaz001+
     			"and ((e.aaa121 in ('A20007','A20085','I10014','A20053','K10054','I10009','A40004') and e.aae002="+SysParam.opym.toString()+") "+
     				   "or (e.aaa121='J10001' and d.aae035="+SysParam.opym.toString()+"))"+
      			"and v.aac001=c.aac001 and s.username=a.aae011 and d.aaz308(+)=v.Aaz308 and v.aaz289=3004"+
				"union all "+
				"select distinct v.aac001,c.eac001,c.aac003,c.aaa029,c.aae135,v.aae140,b.aic020,b.ezd001,e.aaa121,d.aae035,s.operatorname "+
				"from v_ac02 v,aa50 a,ae02 e,ac01 c,sysuser s,ac20ac25 b,ac05 d "+
				"where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=b.Aaz159 and b.aaz001="+aaz001+" and e.aae002="+SysParam.opym.toString()+" "+
      			"and e.aaa121='A20083' and v.eac070='1' and v.aac001=c.aac001 and s.username=a.aae011 and d.aaz308(+)=v.Aaz308 and b.aaz289=3004 "+
      			"order by aae140,eac001";
			odin.loadPageGridWithQueryParams("injurereduce",{querySQL:querySQL,sqlType:"SQL"}); 				
	      //getOrgPersonChangeInfo(aaz001,"add",getOrgPersonChangeInfoSuccess,null,true,true);
	      //and d.aac050 in ('01','02','03')
	   }
	});
	function getOrgPersonChangeInfoSuccess(response){
        var personaddStore=Ext.getCmp("injurereduce").store;
  		var personaddData=new Array(response.data.PLst.length);
  		for(var i=0;i<response.data.PLst.length;i++){
  			personaddData[i]=new Ext.data.Record({});
  			personaddData[i].data.aac001=response.data.PLst[i].aac001; 
  			personaddData[i].data.eac001=response.data.PLst[i].eac001; 
  			personaddData[i].data.aac003=response.data.PLst[i].aac003;
            personaddData[i].data.aaa029=response.data.PLst[i].aaa029;
            personaddData[i].data.aae135=response.data.PLst[i].aae135;
            personaddData[i].data.aae140=response.data.PLst[i].aae140;
            personaddData[i].data.aic020=response.data.PLst[i].aic020;
            personaddData[i].data.ezd001=response.data.PLst[i].ezd001;
            personaddData[i].data.aac050=response.data.PLst[i].aac050;
            personaddData[i].data.aae035=response.data.PLst[i].aae030;
  		}
  		personaddStore.removeAll();
  		personaddStore.add(personaddData);         
	}
	function getChangeInfo(grid,rowIndex,e){
        var aac001=grid.store.data.itemAt(rowIndex).get("aac001");     
		if(aac001!=null){
			window.returnValue=aac001;
		}else{
			window.returnValue=null;
		}
		window.close();	
	}
	var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
	function exportPerson()
	{
		var aaz001=document.all.aaz001.value;
		var aab001=document.all.aab001.value;
		fileNameSim="("+aab001+")";
     	sheetNameSim="("+aab001+")";
		if(aaz001!=null&&aaz001!='')
     	{
     			querySQLSim="select distinct c.eac001 "+'"人员编码" '+",c.aac003 "+'"姓名" '+",c.aae135 "+'"身份证号" '+
	     				",SBP_Public.f_Get_CodeView('AAE140',a.aae140) "+'"险种类型" '+",a.aic020 "+'"缴费基数" '+
	     				",SBP_Public.f_Get_CodeView('EZD001',a.ezd001) "+'"特殊标志" '+
	     				",SBP_Public.f_Get_CodeView('AAC050',d.aac050) "+'"变动类型" '+",d.aae030 "+'"变更时间" '+",s.operatorname "+'"操作员"'+" "+
						"from v_ac20 v,aa50 a,ae02 e,ac01 c,sysuser s,ac05 d "+
						"where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.aac031='3' and v.aaz001="+aaz001+
		     			"and ((e.aaa121 in ('A20007','A20085','I10014','A20053','K10054','I10009','A40004') and e.aae002="+SysParam.opym.toString()+") "+
		     				   "or (e.aaa121='J10001' and d.aae035="+SysParam.opym.toString()+"))"+
		      			"and v.aac001=c.aac001 and s.username=a.aae011 and d.aaz308(+)=v.Aaz308 and v.aaz289=3004"+
						"union all "+
						"select distinct v.aac001,c.eac001,c.aac003,c.aaa029,c.aae135,v.aae140,b.aic020,b.ezd001,e.aaa121,d.aae035,s.operatorname "+
						"from v_ac02 v,aa50 a,ae02 e,ac01 c,sysuser s,ac20ac25 b,ac05 d "+
						"where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=b.Aaz159 and b.aaz001="+aaz001+" and e.aae002="+SysParam.opym.toString()+" "+
		      			"and e.aaa121='A20083' and v.eac070='1' and v.aac001=c.aac001 and s.username=a.aae011 and d.aaz308(+)=v.Aaz308 and b.aaz289=3004 "+
		      			"order by aae140,eac001";
      		
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
</script>
</html>
<tags:SysParam />
<tags:SysCalControl/>

