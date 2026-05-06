<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保移交退费</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>

<script type="text/javascript" src="MedicareFundBack.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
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
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/fundcollection/medicarefundback/SaveAction.do?method=save" method="post">
	<table width="100%"><tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple  selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			   	
			   </tr>
			   <tr>
			      <odin:numberEdit property="aic010" label="补75周岁金额" required="true"></odin:numberEdit>
			      <odin:numberEdit property="aic011" label="补年限金额" required="true"></odin:numberEdit>
			      <odin:numberEdit property="aic012" label="补中断金额金额" required="true"></odin:numberEdit>
			   </tr>
			   <tr>
			      <odin:numberEdit property="aic013" label="改制企业供养金额" required="true"></odin:numberEdit>
			      <odin:numberEdit property="sum" label="退回金额" required="true"></odin:numberEdit>
			   </tr>
			   <tr>
			     <odin:textarea property="aae013" label="备注" colspan="6"></odin:textarea>
			   </tr>
			   	<tr>
			     <odin:textEdit property="aac080"  label="开户银行名称" required="true" />
			     <odin:textEdit property="eac073"  label="开户名" required="true"  maxlength="100"/>
                 <odin:textEdit property="aac078"  label="银行帐号" required="true"  maxlength="80"  />
			   </tr>	    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
		
	</table>
	
	
	<table width="100%">
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名>  <身份证> <补75周岁月数> <补年限月数> <补中断月数>" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>   
         <tr valign="top">
            <td>
               <div id="div_ac01"></div>
            </td>
        </tr>          
</table>
	
	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>	
<odin:editgrid property="ac01" applyTo="div_ac01" topBarId="myToolBar1"  title="" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" /> 
  <odin:gridDataCol name="eac070"/> 
  <odin:gridDataCol name="aic162"/>
  <odin:gridDataCol name="aic001"/>
   <odin:gridDataCol name="aic002"/>
   <odin:gridDataCol name="aic010"/> 
   <odin:gridDataCol name="aic003"/>
   <odin:gridDataCol name="aic011"/>
   <odin:gridDataCol name="aic004"/>
   <odin:gridDataCol name="aic012"/>
   <odin:gridDataCol name="aae002"/>
   <odin:gridDataCol name="aic013"/>
   <odin:gridDataCol name="aic014"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员id" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="160" edited="false" />
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="90" edited="false"/>
  <odin:gridColumn  header="享受待遇状态" width="60" dataIndex="eac070" hidden="true" editor="select" codeType="EAC070" edited="false"/>
  <odin:gridColumn  header="退休时间"  dataIndex="aic162" width="80" hidden="true" edited="false"/>
  <odin:gridColumn  header="移交年月"  dataIndex="aae002" width="80" hidden="true" edited="false"/>
  <odin:gridEditColumn  header="养老缴费月数"  dataIndex="aic001" width="80" hidden="true" editor="text" edited="true"/>
  <odin:gridEditColumn  header="至75周岁月数" dataIndex="aic002" width="100"  editor="text" edited="true" />
  <odin:gridEditColumn  header="补75周岁金额" dataIndex="aic010" width="80" hidden="true" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限月数" dataIndex="aic003" width="80" editor="text" edited="true" />
  <odin:gridEditColumn  header="补年限金额" dataIndex="aic011" width="100" hidden="true" editor="text" edited="true" />
  <odin:gridEditColumn  header="中断月数" dataIndex="aic004" width="100" editor="text" edited="true" />
  <odin:gridEditColumn  header="补中断金额" dataIndex="aic012" width="80" hidden="true" editor="text" edited="true" />
  <odin:gridColumn  header="改制企业供养补助"  dataIndex="aic013" width="80" hidden="true" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" hidden="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
	
	
	
	

</odin:form>
</odin:base>

</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

