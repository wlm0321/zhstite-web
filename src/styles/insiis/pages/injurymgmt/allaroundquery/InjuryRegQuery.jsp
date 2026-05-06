<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员综合查询</title>
<odin:head/>

<script type="text/javascript" src="loadInjuryMessageStub.js"></script>

</head>

<body>
<odin:base>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz127"/>

<table width="98%" align="center">

<odin:gridSelectColJs name="alc027" codeType="alc027" />
<odin:gridSelectColJs name="alc021" codeType="alc021" />
<odin:gridSelectColJs name="elc011" codeType="elc011" />
<odin:gridSelectColJs name="ala015" codeType="ala015" />
<odin:gridSelectColJs name="ala040" codeType="ala040" />
<odin:gridSelectColJs name="alc060" codeType="alc060" />

<odin:grid property="list" title="工伤认定登记信息" width="778" height="410" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz127" />
	<odin:gridDataCol name="aae100" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="alc027"/>
	<odin:gridDataCol name="alc020s" />
	<odin:gridDataCol name="alc026s" />
	<odin:gridDataCol name="elc010" />
	<odin:gridDataCol name="alc021" />
	<odin:gridDataCol name="alc022" />
	<odin:gridDataCol name="elc011" />
	<odin:gridDataCol name="elc022" />
	<odin:gridDataCol name="ala015" />
	<odin:gridDataCol name="alc031s" />
	<odin:gridDataCol name="alc011" />
	<odin:gridDataCol name="alc030" />
	<odin:gridDataCol name="ala040" />
	<odin:gridDataCol name="alc035" />
	<odin:gridDataCol name="elz001" />
	<odin:gridDataCol name="ala040Name" />
	<odin:gridDataCol name="alc060" />
	<odin:gridDataCol name="elc012" />
	<odin:gridDataCol name="elz002" />
	<odin:gridDataCol name="alc060Name" />
	<odin:gridDataCol name="alc040s" />
	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn/>
  	<odin:gridColumn header="工伤认定ID"  width="100" dataIndex="aaz127" />
  	<odin:gridColumn header="工伤单位编码" width="100" dataIndex="aae100" />
  	<odin:gridColumn header="工伤单位名称" width="100" dataIndex="aae044" />
  	<odin:gridColumn header="工伤类别" width="100" dataIndex="alc027" codeType="alc027" editor="select" />
  	<odin:gridColumn header="工伤发生时间" width="100" dataIndex="alc020s" />
	<odin:gridColumn header="申报日期" width="100" dataIndex="alc026s" />
	<odin:gridColumn header="事故地点" width="100" dataIndex="elc010" />
	<odin:gridColumn header="伤害程度" width="100" dataIndex="alc021" codeType="alc021" editor="select" />
	<odin:gridColumn header="伤害部位" width="100" dataIndex="alc022" />
	<odin:gridColumn header="违章指挥" width="100" dataIndex="elc011" codeType="elc011" editor="select" />
	<odin:gridColumn header="事故摘要" width="100" dataIndex="elc022" />
	<odin:gridColumn header="认定结论" width="100" dataIndex="ala015" codeType="ala015" editor="select" />
	<odin:gridColumn header="认定日期" width="100" dataIndex="alc031s" />
	<odin:gridColumn header="认定书编号" width="100" dataIndex="alc011" />
	<odin:gridColumn header="认定单位" width="100" dataIndex="alc030" />
	<odin:gridColumn header="伤残等级" width="100" dataIndex="ala040" codeType="ala040" editor="select" />
	<odin:gridColumn header="伤残等级鉴定编号" width="100" dataIndex="alc035" />
	<odin:gridColumn header="伤残等级鉴定单位" width="100" dataIndex="elz001" />
	<odin:gridColumn header="伤残等级鉴定日期" width="100" dataIndex="ala040Name" />
	<odin:gridColumn header="护理依赖等级" width="100" dataIndex="alc060" codeType="alc060" editor="select" />
	<odin:gridColumn header="护理依赖等级鉴定编号" width="100" dataIndex="elc012" />
	<odin:gridColumn header="护理依赖等级鉴定单位" width="100" dataIndex="elz002" />
	<odin:gridColumn header="护理依赖等级鉴定日期" width="100" dataIndex="alc060Name" />
	<odin:gridColumn header="因工死亡时间" width="100" dataIndex="alc040s" />
	<odin:gridColumn header="备注" width="100" dataIndex="aae013" isLast="true"/>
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
		loadInjuryMessage(aac001,succfun,null);		
	});
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		canSave= true;
	}
	
</script>

</odin:base>
</body>
</html>

