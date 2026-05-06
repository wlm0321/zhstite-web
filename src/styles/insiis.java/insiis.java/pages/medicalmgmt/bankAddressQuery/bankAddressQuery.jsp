<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>邮寄地址/银行账户信息维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<script type="text/javascript" src="bankAddressQuery.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br><br>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/mailaddressadmin/SaveAction.do?method=save" method="post">
<odin:hidden property="eae020"/>
<odin:hidden property="aae1451"/>
<odin:hidden property="akc021"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eke100"/>
<odin:hidden property="flag"/>


<odin:gridSelectColJs name="aae145" codeType="aae145"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="eaz050" codeType="EAZ050"></odin:gridSelectColJs>	
<odin:editgrid property="grid1" title="银行账号信息" width="775" height="200"   
	autoFill="false" pageSize="20" isFirstLoadData="true" forceNoScroll="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	<odin:gridDataCol name="eke100" />
    <odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eaz050" />
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="eae020" />
	<odin:gridDataCol name="akc021" />
	<odin:gridDataCol name="aae008" />
	<odin:gridDataCol name="aae010" />
	<odin:gridDataCol name="eaz049" />
	<odin:gridDataCol name="aae009" />
	<odin:gridDataCol name="eac014" />
	<odin:gridDataCol name="eac015" />
	<odin:gridDataCol name="eac016"  isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="医保人员账户id" dataIndex="eke100" width="100" hidden="true"          />
 	<odin:gridColumn  header="人员id" dataIndex="aac001" width="100" hidden="true"        />
 	<odin:gridColumn  header="银行账号类型" dataIndex="eaz050" width="100"  editor="select"  edited="false"  />
 	<odin:gridColumn  header="支付方式      " dataIndex="aae145" width="100"  codeType="aae145" editor="select"  edited="false"  />
 	<odin:gridColumn  header="医保小险种类型" dataIndex="eae020" width="80"   hidden="true"   />
 	<odin:gridColumn  header="医疗人员类别  " dataIndex="akc021" width="80"   hidden="true"        />
 	<odin:gridColumn  header="开户银行名称  " dataIndex="eaz049" width="150"              />
 	<odin:gridColumn  header="银行行号      " dataIndex="aae008" hidden="true" width="100"              />
 	<odin:gridColumn  header="账户户名  " dataIndex="aae009" width="150"              />
 	<odin:gridColumn  header="银行帐号      " dataIndex="aae010" width="150"          />
 	<odin:gridColumn  header="收款人姓名    " dataIndex="eac014" width="80"              />
 	<odin:gridColumn  header="收款人地址    " dataIndex="eac015" width="180"              />
 	<odin:gridColumn  header="收款人邮政编码  " dataIndex="eac016" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
			{
		        data:[]
		    }
</odin:gridJsonData>
</odin:editgrid>  
</odin:form>
<script>
Ext.onReady(function(){


});
</script>
</odin:base>
</body>
</html>


