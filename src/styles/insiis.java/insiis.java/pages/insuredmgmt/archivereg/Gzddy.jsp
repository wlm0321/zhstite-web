<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>个帐单打印</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="Gzddy.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>

   	<odin:groupBox title="查询信息">
			<table border="0" id="myform2" align="left" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140" label="险种" codeType="AAE140" filter="(aaa102 in('10','11'))"  value="10"  />             
			   		<odin:dateEdit property="aae0031" label="打印年份开始" required="true"  format="Y"/>
			   		<odin:dateEdit property="aae0032" label="打印年份结束" required="true"  format="Y" />
			   		<td><odin:button text="查询(alt+Q)"  handler="getOldAgeInsureInfos"/></td>              
			   	
			   </tr> 	  		   
			</table>
		</odin:groupBox> 
      <table><tr><td><div id="gridDiv_grid5"></div></td></tr></table>
 
 <odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
 <odin:toolBar property="myToolBar1">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	   <odin:buttonForToolBar text="打印养老对账单" handler="billPrintData" isLast="true"></odin:buttonForToolBar> 
	  </odin:toolBar>
<odin:gridWithPagingTool property="grid4" applyTo="gridDiv_grid5" topToolBar="myToolBar1" title="养老保险在职职工个人年度帐户" counting="true" grouping="true" groupCol="aae001" autoFill="false"  width="786" height="330">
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
    <odin:gridDataCol name="eac058" />  
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年末累计缴费月数" width="100" dataIndex="eac058" />
  <odin:gridColumn  header="本年本金" countType="sum" summaryRenderer="odin.defaultSumRender"  width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="laterYearMoney"/>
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
</odin:gridWithPagingTool>
 </odin:base>
</body>
</html>
<tags:SysParam/> 

