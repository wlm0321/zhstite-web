<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="queryItemStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
</script>
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="aka130" codeType="aka130"/>
<odin:editgrid property="grid2" title="结算信息"  counting="true" grouping="true" groupCol="费用分组" width="780" height="420">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001" />
	  <odin:gridDataCol name="aac003" />	  
	  <odin:gridDataCol name="akc021" />
	  <odin:gridDataCol name="ake010" />   
	  <odin:gridDataCol name="aka130"/>
	  <odin:gridDataCol name="akb081" type="float"/>
	  <odin:gridDataCol name="akc264" type="float"/>
	  <odin:gridDataCol name="elc007" type="float"/>
	  <odin:gridDataCol name="ake034" type="float"/>
	  <odin:gridDataCol name="ake043" type="float"/>
	  <odin:gridDataCol name="ake039" type="float" />
	  <odin:gridDataCol name="ake029" type="float" />
	  <odin:gridDataCol name="aka069" type="float" />
	  <odin:gridDataCol name="akc228" type="float" />
	  <odin:gridDataCol name="ekc058" type="float" /> 
	  <odin:gridDataCol name="费用分组" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel> 
	  <odin:gridColumn  header="社保编码" dataIndex="aac001" width="100"/>
	  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
	  <odin:gridColumn  header="医疗人员类别"  dataIndex="akc021" codeType="akc021" editor="select" edited="false" width="120"/>
	  <odin:gridColumn  header="结算日期" dataIndex="ake010" width="100"/>
	  <odin:gridColumn  header="医疗类别" dataIndex="aka130" codeType="aka130" editor="select" edited="false" width="100"/>
	  <odin:gridColumn  header="费用总额"  countType="sum" dataIndex="akb081" width="100"/>
	  <odin:gridColumn  header="医保费用"  countType="sum" dataIndex="akc264" width="100"/>
	  <odin:gridColumn  header="实际报销费用"  countType="sum" dataIndex="elc007" width="120"/>
  	  <odin:gridColumn  header="卡付金额"  countType="sum" dataIndex="ake034" width="100"/>
  	  <odin:gridColumn  header="记账金额"  countType="sum" dataIndex="ake043" width="100"/>
  	  <odin:gridColumn  header="统筹金额"  countType="sum" dataIndex="ake039" width="100"/>
      <odin:gridColumn  header="大额支付金额"  countType="sum" dataIndex="ake029" width="120"/>
	  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="100"/>
	  <odin:gridColumn  header="自费费用"   countType="sum" dataIndex="akc228" width="100"/>
	  <odin:gridEditColumn  header="可报费用"  countType="sum" dataIndex="ekc058" editor="number" width="100"/>
	  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
<script>
    var obj = window.dialogArguments;
	Ext.onReady(function(){
			var itemStore = Ext.getCmp("grid2").store;
			itemStore.removeAll();
			itemStore.add(obj.itemData);
	  	});
</script>
</body>
</html>

