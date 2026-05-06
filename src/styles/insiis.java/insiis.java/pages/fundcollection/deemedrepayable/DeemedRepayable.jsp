<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位视同年限补缴</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeemedRepayable.js"></script>
<script type="text/javascript" src="getOrgPersonStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/deemedrepayable/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
    	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	
	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="520"/>
		   </tr>
	    </table>
    </odin:groupBox>
    <odin:groupBox title="业务信息">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aab033" label="征收方式" codeType="AAB033" onchange="getEaa035()" editor="false" required="true"/>
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035" editor="false"/>
			</tr>
			<tr>
				<odin:textEdit property="aic001" label="视同缴费年限(总月数)" readonly="true" value="0"/>
				<odin:textEdit property="aae020" label="补缴总金额" value="0" readonly="true" required="true"></odin:textEdit>
			</tr>
	    </table>
    </odin:groupBox>
    
	<odin:groupBox title="盘片导入(盘片格式<手册号> <姓名> <身份证> <视同年限> <补缴金额>)">
		<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
		       <td><odin:checkbox property="port" label="使用导盘" onclick="changeflag()"></odin:checkbox>
		   </tr>	    		   
		</table>
	</odin:groupBox>
	
<odin:toolBar property="myToolBar">	
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove" cls="x-btn-text-icon" tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
  <odin:separator/>
  <odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true" cls="x-btn-text-icon" tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>   
</odin:toolBar>
	<odin:gridSelectColJs name="aaa029" codeType="AAA029" ></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="人员信息" topBarId="myToolBar" filterFunc="doFilterCheck"
				 width="784" sm="row" height="250" afteredit="change2">
        <odin:gridDataModel>
            <odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aaa029" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007" />
			<odin:gridDataCol name="aic001" />
			<odin:gridDataCol name="aae020" isLast="true" />
         </odin:gridDataModel>
         <odin:gridColumnModel>
    		<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" 
								checkBoxClick="change" checkBoxSelectAllClick="changeAll" edited="true"/>
			<odin:gridColumn header="人员参保明细ID" dataIndex="aaz159" edited="false" hidden="true"/>
			<odin:gridColumn header="人员ID" width="80" dataIndex="aac001" edited="false" hidden="true"/>
			<odin:gridColumn header="人员编码" width="80" dataIndex="eac001" edited="false"/>
			<odin:gridColumn header="人员姓名" width="80" dataIndex="aac003" />
			<odin:gridColumn header="证件类型" width="80" dataIndex="aaa029" editor="select" edited="false"/>
			<odin:gridColumn header="证件号码" width="150" dataIndex="aae135"/>
            <odin:gridColumn header="参加工作日期" width="100" dataIndex="aac007"/>
            <odin:gridColumn header="视同缴费年限" width="100" dataIndex="aic001" editor="number" edited="true"/>
            <odin:gridColumn header="补缴金额" width="100" dataIndex="aae020" decimalPrecision="2" editor="number" edited="true" isLast="true"/>
         </odin:gridColumnModel>	
         <odin:gridJsonData>
		  {
	          data:[]
	      }
	  </odin:gridJsonData>
	  </odin:editgrid>
<odin:hidden property="aab119" value="0"/>
</odin:form>
</odin:base>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
		var f="aaa102 in ('2','3')";
		odin.loadDataForSelectStore('aab033',"AAB033",null,f,null);
		odin.setSelectValue('aab033',aab033);
   		document.all.port.checked=true;
   }
   );
</script>
</html>
<tags:SysParam />
<tags:SysCalControl/>


