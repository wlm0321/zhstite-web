<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>个帐封存</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ArchiveAccount.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/insuredmgmt/archivequery/getOldAgeAccountInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/archiveaccount/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	
	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
		   <tr>
		   		<odin:select label="账户类型" property="aaa119" codeType="AAA119" editor="false" />
		   		<td>
		   		<odin:button handler="search" text="查询"></odin:button>
		   		</td>
		   </tr>
	    </table>
    </odin:groupBox>
    
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:editgrid property="grid4" title="养老保险在职职工个人年度帐户" sm="row" afteredit="updateFlag"	grouping="true"
				groupCol="aaa119" autoFill="false" forceNoScroll="false"  width="800" height="330">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aaz117" />
		<odin:gridDataCol name="flag" />
		<odin:gridDataCol name="aaz117" />
  		<odin:gridDataCol name="aaa119" />
		<odin:gridDataCol name="aae001" />  
		<odin:gridDataCol name="eac040" />   
		<odin:gridDataCol name="lastYearMoney"/>
		<odin:gridDataCol name="lastYearPersonMoney"/>  
		<odin:gridDataCol name="lastYearAccrual"/>  
		<odin:gridDataCol name="lastYearPersonAccrual"/>
		<odin:gridDataCol name="payBase"/>
		<odin:gridDataCol name="payMonths"/>
		<odin:gridDataCol name="thisYearMoney"/>
		<odin:gridDataCol name="thisYearPersonMoney"/>
		<odin:gridDataCol name="thisYearAccrual"/>  
		<odin:gridDataCol name="thisYearPersonAccrual"/>  
		<odin:gridDataCol name="laterYearMoney"/>
		<odin:gridDataCol name="laterYearPersonMoney" />   
		<odin:gridDataCol name="eia001"/> 
		<odin:gridDataCol name="eac038" />  
		<odin:gridDataCol name="eic209" />  
		<odin:gridDataCol name="eac058" />  
		<odin:gridDataCol name="eic208" isLast="true"/>
	</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="个人账户年度台账ID" dataIndex="aaz117" edited="false" hidden="true"/>
  <odin:gridColumn  header="修改标志" dataIndex="flag" edited="false" hidden="true"/>
  <odin:gridColumn  header="账户类型" width="110" dataIndex="aaa119" codeType="AAA119" editor="select" edited="false" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001"  edited="false"/>
  <odin:gridColumn  header="账户标志" width="60" dataIndex="eac040" editor="select" codeType="EAC040"/>
  <odin:gridColumn  header="上年末累计储存额" width="120" dataIndex="lastYearMoney"  edited="false"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" width="150" dataIndex="lastYearAccrual"  edited="false"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual"  edited="false"/>
  <odin:gridColumn  header="本年缴费基数" width="100" dataIndex="payBase"  edited="false"/>
  <odin:gridColumn  header="本年缴费月数" width="100" dataIndex="payMonths"  edited="false"/>
  <odin:gridColumn  header="本年末累计缴费月数" width="100" dataIndex="eac058"  edited="false"/>
  <odin:gridColumn  header="本年本金" width="80" dataIndex="thisYearMoney" edited="false"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney" edited="false"/>
  <odin:gridColumn  header="本年利息" width="80" dataIndex="thisYearAccrual" edited="false"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual" edited="false"/> 
  <odin:gridColumn  header="年末累计储存额" width="120" dataIndex="laterYearMoney" edited="false"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="laterYearPersonMoney" edited="false"/>
  <odin:gridColumn  header="记账利率" width="80" dataIndex="eia001" edited="false"/> 
  <odin:gridColumn  header="结息截至年月" width="90" dataIndex="eac038" edited="false"/>
  <odin:gridColumn  header="缴费备注" width="220" dataIndex="eic209" edited="false" hidden="true"/>
  <odin:gridColumn  header="基数备注" width="220" dataIndex="eic208" edited="false" hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
</odin:form>
</odin:base>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
   }
   );
</script>
</html>
<tags:SysParam />
<tags:SysCalControl/>


