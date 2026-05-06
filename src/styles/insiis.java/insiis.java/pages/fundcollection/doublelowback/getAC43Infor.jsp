<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String eaz035 = request.getParameter("eaz035");
%>
<html>
<head>
<title>欠费确认</title>
<odin:head/>
<script type="text/javascript" src="getAc43InfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aae140" codeType="AAE140" />
<odin:gridSelectColJs name="ezd001" codeType="EZD001" />
<odin:gridSelectColJs name="aae078" codeType="AAE078" />
<odin:grid property="oweList" title="欠费明细" width="700" height="300" autoFill="true" counting="true" >
<odin:gridJsonDataModel>

	<odin:gridDataCol name="aae002" />
	<odin:gridDataCol name="aae003" />
	<odin:gridDataCol name="aae140" />
	<odin:gridDataCol name="aae058" />
	<odin:gridDataCol name="aae020" />
	<odin:gridDataCol name="aae022" />
	<odin:gridDataCol name="aae024" />
	<odin:gridDataCol name="ezd001" />
	<odin:gridDataCol name="aae078" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
		<odin:gridColumn header="业务期" width="70" dataIndex="aae002" edited="false"/>
		<odin:gridColumn header="应缴年月" width="70" dataIndex="aae003" edited="false"/>
		<odin:gridColumn header="险种类型" width="70" dataIndex="aae140" edited="false"/>
		<odin:gridColumn header="总金额" width="70" dataIndex="aae058" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="单位应缴金额" width="70" dataIndex="aae020" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="个人应缴金额" width="70" dataIndex="aae022" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="财政应拨款金额" width="70" dataIndex="aae024" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="特殊标志" width="70" dataIndex="ezd001"  codeType="AAE078" editor="select" edited="false"/>
		<odin:gridColumn header="足额到账标志" width="70" dataIndex="aae078"  codeType="AAE078" editor="select" edited="false" isLast="true"/>
		

</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

<script>
	window.returnValue=false;
	function yes(){
		window.returnValue=true;
		window.close();
	}
	function no(){
		window.returnValue=false;
		window.close();
	}
	Ext.onReady(function(){
		var eaz035 = '<%=eaz035%>';
		getAc43Info(eaz035,getAc43InfoSucess,getAc43InfoFail);
	});
	function getAc43InfoSucess(response){
<!--		alert("sucess");-->
		var ac43Store = Ext.getCmp("oweList").store;
		var ac43Data=new Array(response.data.ac43List.length);
		for(var i=0; i<response.data.ac43List.length; i++){
			ac43Data[i]=new Ext.data.Record({});
			ac43Data[i].data.aae002=response.data.ac43List[i].aae002;
			ac43Data[i].data.aae003=response.data.ac43List[i].aae003;
			ac43Data[i].data.aae140=response.data.ac43List[i].aae140;
			ac43Data[i].data.aae058=response.data.ac43List[i].aae058;
			ac43Data[i].data.aae020=response.data.ac43List[i].aae020;
			ac43Data[i].data.aae022=response.data.ac43List[i].aae022;
			ac43Data[i].data.aae024=response.data.ac43List[i].aae024;
			ac43Data[i].data.ezd001=response.data.ac43List[i].ezd001;
			ac43Data[i].data.aae078=response.data.ac43List[i].aae078;
		}
		ac43Store.removeAll();
	  	ac43Store.add(ac43Data);
	}
	
	function getAc43InfoFail(response){
		odin.showErrorMessage(response);
	}
</script>
</odin:base>
</body>
</html>

