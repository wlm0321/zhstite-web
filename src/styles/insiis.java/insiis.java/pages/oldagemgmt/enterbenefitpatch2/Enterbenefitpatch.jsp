<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新增人员导入</title>
<odin:head/>
<script type="text/javascript" src="Enterbenefitpatch.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript" src="loadBasicInfoStub.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterbenefitpatch2/SaveAction.do?method=save" method="post">

<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>					
					<tags:BasicCorpInfoSimple selectSuccess="doChange" selectFailure="doChangeFail"/> 							 		 
					<td width="40"></td><TD><odin:button handler="doQuery" text="查询"/></TD>
				</tr>
				<tr>					
     				<odin:select property="eab009"  codeType="eab009" label="街道"  ></odin:select>
     				<odin:select property="aae008"  codeType="aae008" label="银行"  ></odin:select>
     				<odin:textEdit property="aae002"  label="业务期"/>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<odin:hidden property="aac001"/>
<odin:hidden property="gridAac001"/>
</table>
	
	<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
	<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eab030" codeType="eab030" ></odin:gridSelectColJs>
	  
	<odin:editgrid property="list" title="新增人员列表"   width="775" height="400" autoFill="false" sm="row">
	<odin:gridJsonDataModel>
	
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aac001" /> 		
		<odin:gridDataCol name="aac003" /> 
		<odin:gridDataCol name="aae135" />   
		<odin:gridDataCol name="aac004" /> 
		<odin:gridDataCol name="eae030" /> 
		<odin:gridDataCol name="eae031" /> 
		<odin:gridDataCol name="eic022" /> 
		<odin:gridDataCol name="eic019" /> 
		<odin:gridDataCol name="eab009" /> 
		<odin:gridDataCol name="aae006" /> 
		<odin:gridDataCol name="aae007" /> 
		<odin:gridDataCol name="aae005" /> 
		<odin:gridDataCol name="aab001" /> 
		<odin:gridDataCol name="aic165" /> 
		<odin:gridDataCol name="aac054" />
		<odin:gridDataCol name="aic162" /> 
		<odin:gridDataCol name="aa" />
		<odin:gridDataCol name="bb" />
		<odin:gridDataCol name="eic009" />
		<odin:gridDataCol name="eac062" /> 
		<odin:gridDataCol name="eac063" /> 
		<odin:gridDataCol name="aae008" /> 
		<odin:gridDataCol name="aae010"/> 
		<odin:gridDataCol name="flag" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		<odin:gridColumn  header="" dataIndex="aac001" hidden="true" width="55"/>
		<odin:gridColumn  header="姓名"  dataIndex="aac003"  width="55"/>
		<odin:gridColumn  header="身份证号"  dataIndex="aae135" width="180"/>
  		<odin:gridColumn  header="性别" dataIndex="aac004" width="55" editor="select"/>
  		<odin:gridColumn  header="开始缴费时间" dataIndex="eae030" width="100"/>
  		<odin:gridColumn  header="截至缴费时间" dataIndex="eae031" width="100"/>
  		<odin:gridColumn  header="累计缴费年限" dataIndex="eic020" width="100" />
  		<odin:gridColumn  header="缴费类型" dataIndex="eic019" width="150"/>
  		<odin:gridColumn  header="街道" dataIndex="eab009" width="100" editor="select"/>
  		<odin:gridColumn  header="家庭地址" dataIndex="aae006"  width="150"/>
  		<odin:gridColumn  header="邮编" dataIndex="aae007" width="80"/>
  		<odin:gridColumn  header="电话" dataIndex="aae005"  width="100"/>
  		<odin:gridColumn  header="单位编号" dataIndex="aab001"  width="100"/>
  		<odin:gridColumn  header="缴费金额" dataIndex="aic165" width="70"/>
  		<odin:gridColumn  header="缴费时间" dataIndex="aac054" width="70"/>	
  		<odin:gridColumn  header="退休时间" dataIndex="aic162" width="70"/>
  		<odin:gridColumn  header="基本养老金" dataIndex="aa" width="70" editor="number" edited="false" />
  		<odin:gridColumn  header="2011土征补贴" dataIndex="bb" width="70" editor="number" edited="false" />
  		<odin:gridColumn  header="发放金额" dataIndex="eic009" width="70" editor="number" edited="false" />
  		<odin:gridColumn  header="补发月数" dataIndex="eac062" width="70"/>
  		<odin:gridColumn  header="补发金额" dataIndex="eac063" width="70" editor="number" edited="false" />
  		<odin:gridColumn  header="银行行号" dataIndex="aae008"  width="100" editor="select"/>
		<odin:gridColumn  header="帐号账号" dataIndex="aae010" width="150"/>
		<odin:gridColumn  header="是否到帐" dataIndex="flag" width="80" isLast="true" />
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
		document.all.aae002.value=SysParam.pyym; 	
	});
	

	
	
</script>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>
 <tags:SysParam />

