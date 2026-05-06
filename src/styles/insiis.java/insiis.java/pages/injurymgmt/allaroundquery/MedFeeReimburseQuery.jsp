<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员综合查询</title>
<odin:head/>

<script type="text/javascript" src="loadMedFeeMessageStub.js"></script>

</head>

<body>
<odin:base>

<odin:hidden property="aac001"/>

<table width="98%" align="center">

<odin:gridSelectColJs name="aae145" codeType="aae145" />
<odin:gridSelectColJs name="aae008" codeType="aae008" />

<odin:grid property="list" title="工伤医疗费报销信息" width="778" height="410" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz127" />
	<odin:gridDataCol name="aae002"/>
	<odin:gridDataCol name="eab001" />
	<odin:gridDataCol name="aae044s" />
	<odin:gridDataCol name="elc002s" />
	<odin:gridDataCol name="elc003s"/>
	<odin:gridDataCol name="aaz107" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="elc004" />
	<odin:gridDataCol name="elc005" />
	<odin:gridDataCol name="elc006" />
	<odin:gridDataCol name="elc017" />
	<odin:gridDataCol name="elc018" />
	<odin:gridDataCol name="elc019" />
	<odin:gridDataCol name="elc007" />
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
  	<odin:gridColumn header="工伤单位名称" width="100" dataIndex="aae044s" />
  	<odin:gridColumn header="入院时间" width="100" dataIndex="elc002s" />
  	<odin:gridColumn header="出院时间" width="100" dataIndex="elc003s" />
  	<odin:gridColumn header="医疗机构ID" width="100" dataIndex="aaz107" />
  	<odin:gridColumn header="医疗机构名称" width="100" dataIndex="aae044" />
  	<odin:gridColumn header="医疗费用总额" width="100" dataIndex="elc004" />
  	<odin:gridColumn header="剔除费用" width="100" dataIndex="elc005" />
  	<odin:gridColumn header="冲抵费用" width="100" dataIndex="elc006" />
	<odin:gridColumn header="交通费" width="100" dataIndex="elc017" />
	<odin:gridColumn header="住宿费" width="100" dataIndex="elc018" />
	<odin:gridColumn header="伙食费" width="100" dataIndex="elc019" />  	
  	<odin:gridColumn header="实际报销费用" width="100" dataIndex="elc007" />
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
		loadMedFeeMessage(aac001,succfun,failfun);		
	});
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list2.length);
  		for(i=0;i<response.data.list2.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list2[i]);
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

