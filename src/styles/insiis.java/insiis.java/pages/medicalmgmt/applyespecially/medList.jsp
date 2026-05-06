<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医嘱明细</title>
<odin:head/>
<script type="text/javascript" src="queryMedList.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
</script>
<odin:gridSelectColJs name="ake003" codeType="AKE003"></odin:gridSelectColJs>
<odin:editgrid property="grid2" title="医嘱明细信息" width="768" height="250">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="ekd007" />
	  <odin:gridDataCol name="ake003" />	  
	  <odin:gridDataCol name="ake005" />
	  <odin:gridDataCol name="ake006" />   
	  <odin:gridDataCol name="aka074"/>
	  <odin:gridDataCol name="aka067" />
	  <odin:gridDataCol name="aka068" type="float"/>
	  <odin:gridDataCol name="akc226" type="float" />
	  <odin:gridDataCol name="aae019" type="float" />
	  <odin:gridDataCol name="aka069" type="float" />
	  <odin:gridDataCol name="akc228" type="float" />
	  <odin:gridDataCol name="ekc058" type="float" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" width="25" header="序号"  dataIndex="ekd007" />
	  <odin:gridColumn  header="类别" dataIndex="ake003" codeType="AKE003" edited="false" editor="select"/>
	  <odin:gridColumn  header="项目编号" dataIndex="ake005" />
	  <odin:gridColumn  header="项目名称" dataIndex="ake006" />
	  <odin:gridColumn  header="规格"  dataIndex="aka074" />
	  <odin:gridColumn  header="单位" dataIndex="aka067" />
	  <odin:gridColumn  header="单价" dataIndex="aka068" />
	  <odin:gridEditColumn  header="数量"  dataIndex="akc226" editor="number"/>
	  <odin:gridColumn  header="金额"  dataIndex="aae019" />
	  <odin:gridColumn  header="自负比例"  dataIndex="aka069" />
	  <odin:gridColumn  header="自费费用"  dataIndex="akc228" />
	  <odin:gridEditColumn  header="可报费用"  dataIndex="ekc058" editor="number" isLast="true"/>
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
			var fyze=0;
			var zffy=0;
			var kbfy=0;
			itemStore.removeAll();
			itemStore.add(obj.itemData);
			for(i=0;i<itemStore.getCount();i++){
	  	    	var rs = itemStore.getAt(i);
	  	    	fyze=fyze+rs.get('aae019');
	  	       	zffy=zffy+rs.get('akc228');
	  	       	kbfy=kbfy+rs.get('ekc058');
	  	    }
	  	    document.all.fyze.value=odin.round(fyze,2);
	  	    document.all.zffy.value=odin.round(zffy,2);
	  	    document.all.kbfy.value=odin.round(kbfy,2);
	  	});
</script>
<odin:groupBox title="费用合计">
<table width="98%" >
	<tr>
	<odin:textEdit property="fyze" label="费用总额" readonly="true" ></odin:textEdit>
	<odin:textEdit property="zffy" label="自费费用" readonly="true"  ></odin:textEdit>
	<odin:textEdit property="kbfy" label="可报费用" readonly="true"  ></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
</body>
</html>

