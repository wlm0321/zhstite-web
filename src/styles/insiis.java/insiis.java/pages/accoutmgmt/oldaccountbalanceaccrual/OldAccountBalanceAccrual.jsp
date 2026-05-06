<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="oldaccountbalanceaccrual.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="只结当年" handler="save1" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="全部重结" handler="save2" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
  </table>
<tags:BasicEmpInfo onPersonSelected="getPersonOldAgeAccountInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldaccountbalanceaccrual/SaveAction.do?method=save" >
<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aae140" label="养老险种" codeType="AAE140" required="true"/> 
	     <odin:select property="eac040" label="账户结息类型" codeType="EAC040" required="true"/>  
		 <odin:dateEdit property="eac038" label="结息截至年月" format="Ym" required="true"/>
	   </tr>			     		   
	</table>
</odin:groupBox>
<odin:hidden property="aac003"/>
<odin:hidden property="aac001"/>
<odin:hidden property="flag"/>
<table><tr><td><div id="gridDiv_grid5"></div></td></tr></table>
<table><tr><td><div id="gridDiv_grid5_2"></div></td></tr></table>
</odin:form>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid property="grid4" applyTo="gridDiv_grid5" title="养老保险在职职工个人年度帐户" autoFill="false"  width="786" height="220">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa119" />
  <odin:gridDataCol name="aae001" />   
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
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年本金" width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" width="120" dataIndex="laterYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="laterYearPersonMoney"/>
  <odin:gridColumn  header="记账利率" width="80" dataIndex="eia001"/> 
  <odin:gridColumn  header="结息截至年月" width="90" dataIndex="eac038"/>
  <odin:gridColumn  header="缴费备注" width="220" dataIndex="eic209"/>
  <odin:gridColumn  header="基数备注" width="220" dataIndex="eic208" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="grid5" applyTo="gridDiv_grid5_2" title="养老保险个人实时账户" autoFill="false"  width="786" height="100">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae240" />
  <odin:gridDataCol name="eac047" />
  <odin:gridDataCol name="aae238" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae206" />
  <odin:gridDataCol name="aae237" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="账户金额" width="100" dataIndex="aae240" />
  <odin:gridColumn  header="累计缴费月数" width="100" dataIndex="eac047" />
  <odin:gridColumn  header="本金" width="100" dataIndex="aae238" />
  <odin:gridColumn  header="当前有效标志" width="80" dataIndex="aae100" codeType="AAE100" editor="select" edited="false"/>
  <odin:gridColumn  header="账户建立年月" width="80" dataIndex="aae206" />
  <odin:gridColumn  header="账户终结日期" width="100" dataIndex="aae237" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>

</body>
</html>

