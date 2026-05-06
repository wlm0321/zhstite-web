<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员综合查询</title>
<odin:head/>

<script type="text/javascript" src="loadBenefitPayMessageStub.js"></script>

</head>

<body>
<odin:base>

<odin:hidden property="aac001"/>

<table width="98%" align="center">

<odin:gridSelectColJs name="eae003" codeType="eae003" />
<odin:gridSelectColJs name="eae014" codeType="eae014" />
<odin:gridSelectColJs name="aae145" codeType="aae145" />
<odin:gridSelectColJs name="aae008" codeType="aae008" />


<odin:grid property="list" title="工伤待遇支付记录信息" width="778" height="410" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aae002"/>
	<odin:gridDataCol name="eab001" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="eac064"/>
	<odin:gridDataCol name="aaa036" />
	<odin:gridDataCol name="aaa037"/>
	<odin:gridDataCol name="aae019"/>
	<odin:gridDataCol name="aae145" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn/>
  	<odin:gridColumn header="业务期" width="100" dataIndex="aae002" />
  	<odin:gridColumn header="工伤单位编码" width="100" dataIndex="eab001" />
  	<odin:gridColumn header="工伤单位名称" width="100" dataIndex="aae044" />
  	<odin:gridColumn header="应支付年月" width="100" dataIndex="eac064" />
  	<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
  	<odin:gridColumn header="待遇项目名称" width="100" dataIndex="aaa037" />
  	<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" />
  	<odin:gridColumn header="支付方式" width="100" dataIndex="aae145" codeType="aae145" editor="select" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
</table>

<script>
	Ext.onReady(function(){
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
		var aac001 = document.all.aac001.value;
		loadBenefitPayMessage(aac001,succfun,failfun);		
	});
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list3.length);
  		for(i=0;i<response.data.list3.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list3[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		canSave= true;
	}
	
	function failfun(response){
		odin.showErrorMessage(response);
	}
	
</script>

</odin:base>
</body>
</html>

