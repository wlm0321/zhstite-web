<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkUnitsInsureStatetwoStub.js"></script>
<script type="text/javascript" src="personInsureChange.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="checkPersonIsRetireOrNotStub.js"></script>
<script type="text/javascript" src="checkUnitsInsureStateStub.js"></script>
<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getUnitsInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
    <odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="resetPersonInfo"/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/personinsurechange/SaveAction.do?method=Save" method="post">

<table width="100%" >
  <tr  id=aaa>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			  	   <odin:hidden property="aab001_" />
				   <odin:hidden property="aab004_" />
				   <odin:hidden property="aac001" />
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
		 <tr valign="top">
         <td>
			<odin:groupBox title="业务信息">
				<table border="0" id="yw" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />
				   <tr>
				     <odin:select property="aac050" label="变动类型" codeType="AAC050" value="29" filter="(aaa102 in('29'))" required="true"  />  
					 <odin:select property="aae160" label="变动原因"    codeType="AAE160" filter="(aaa102 in('95','96','97','98','99'))" value="98"   required="true"/>
					 <odin:dateEdit property="aae035" label="变动日期"    readonly="true" />
				   </tr>	
				   <tr>
				    <td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="checked" onclick="changeFlag()" /></td>
				    </tr>    		   
				</table>
			</odin:groupBox>
        </td>
        </tr>
        <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
   </tr>    
   <tr valign="top">
            <td>
               <div id="div_ab03"></div>
            </td>
   </tr>              
  <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证> )">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
			<odin:editgrid property="ac01"  topBarId="myToolBar1" title="参保人员列表"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>

<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50" hidden="false"/>
  <odin:gridColumn  header="人员编码" hidden="false" dataIndex="eac001" width="100" edited="false"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="100" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>


<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs> 
<odin:toolBar  property="gridToolBar">
  	 <odin:fill></odin:fill>
  	 <odin:separator/>
  	<odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove"    cls="x-btn-text-icon"  tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
	<odin:separator/>
	<odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true"   cls="x-btn-text-icon"  tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>
</odin:toolBar> 
<odin:editgrid property="ab02" applyTo="div_ab02" filterFunc="doFilterCheck" autoFill="true" forceNoScroll="true" topBarId="gridToolBar" width="784" height="250"  autoFill="false"  title="人员变更前险种"  >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check2"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="选择" width="40" gridName="ab02" dataIndex="check2" edited="false" checkBoxClick="checkBoxClick" editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  
editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  
editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 
editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false"
editor="select" codeType="AAZ289" edited="false"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="ab03" applyTo="div_ab03" width="784" height="250"  autoFill="false"  title="人员变更后险种"  >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check1"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn header="选择" width="40" gridName="ab03"  dataIndex="check1" edited="false" checkBoxClick="checkBoxClick1" editor="checkbox" edited="true"/>
<odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  
editor="select" codeType="AAE140" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  
editor="select" codeType="EZD001" edited="false"/>
<odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 
editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false"
editor="select" codeType="AAZ289" edited="false"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
       time();
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>




