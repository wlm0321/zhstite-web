<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员综合查询</title>
<odin:head/>

<script type="text/javascript" src="loadConfirmMessageStub.js"></script>

</head>

<body>
<odin:base>

<odin:hidden property="aac001"/>

<table width="98%" align="center">

<odin:gridSelectColJs name="ala041" codeType="ala041" />
<odin:gridSelectColJs name="aae145" codeType="aae145" />
<odin:gridSelectColJs name="aae008" codeType="aae008" />


<odin:grid property="list" title="工伤待遇核定信息" width="778" height="410" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz127" />
	<odin:gridDataCol name="aae002"/>
	<odin:gridDataCol name="eab001" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="ala041" />
	<odin:gridDataCol name="elc001"/>
	<odin:gridDataCol name="eae007"/>
	<odin:gridDataCol name="eac046"/>
	<odin:gridDataCol name="aae145"/>
	<odin:gridDataCol name="aae008"/>
	<odin:gridDataCol name="aae010"/>
	<odin:gridDataCol name="eaz049"/>
	<odin:gridDataCol name="aae009"/>
	<odin:gridDataCol name="eac014"/>
	<odin:gridDataCol name="eac015"/>
	<odin:gridDataCol name="eac016"/>
	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn/>
  	<odin:gridColumn header="工伤认定ID"  width="100" dataIndex="aaz127" />
  	<odin:gridColumn header="业务期" width="100" dataIndex="aae002" />
  	<odin:gridColumn header="工伤单位编码" width="100" dataIndex="eab001" />
  	<odin:gridColumn header="工伤单位名称" width="100" dataIndex="aae044" />
  	<odin:gridColumn header="工伤待遇类别" width="100" dataIndex="ala041" codeType="ala041" editor="select" />
  	<odin:gridColumn header="工伤前12个月平均缴费基数" width="100" dataIndex="elc001" />
  	<odin:gridColumn header="待遇享受开始年月" width="100" dataIndex="eae007" />
  	<odin:gridColumn header="支付总额" width="100" dataIndex="eac046" />
  	<odin:gridColumn header="支付方式" width="100" dataIndex="aae145" codeType="aae145" editor="select" />
  	<odin:gridColumn header="银行行号" width="100" dataIndex="aae008" codeType="aae008" editor="select" />
  	<odin:gridColumn header="银行帐号" width="100" dataIndex="aae010" />
  	<odin:gridColumn header="开户银行" width="100" dataIndex="eaz049" />
  	<odin:gridColumn header="开户名" width="100" dataIndex="aae009" />
  	<odin:gridColumn header="收款人姓名" width="100" dataIndex="eac014" />
  	<odin:gridColumn header="收款人地址" width="100" dataIndex="eac015" />
  	<odin:gridColumn header="收款人邮政编码" width="100" dataIndex="eac016" />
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
		loadConfirmMessage(aac001,succfun,failfun);		
	});
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list1.length);
  		for(i=0;i<response.data.list1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list1[i]);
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

