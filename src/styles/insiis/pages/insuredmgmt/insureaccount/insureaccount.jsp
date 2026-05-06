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
<body >
<odin:base>
<script type="text/javascript" src="insureaccount.js"></script>
<script type="text/javascript" src="checkkc51InfoStub.js"></script>
<script type="text/javascript" src="checkac41InfoStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:form  action="/com/insigma/siis/local/module/insuredmgmt/insureaccount/SaveAction.do?method=save" method="post">


<odin:hidden property="aac003" />
<odin:hidden property="aac001" />
<odin:hidden property="eac001" />
<odin:hidden property="aae135" />


<odin:groupBox title="到账信息">
		<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			   <tr>
		<odin:numberEdit  property="eac151"  label="税号" />
		<odin:numberEdit  property="aae079"  label="到账时间" maxlength="8" required="true"/>
	    <td><odin:button text="查询"  handler="checkac41"/></td>   
	   </tr>	
	    <tr>
		<odin:numberEdit  property="aae030"  label="待遇享受开始时间" maxlength="8"/>
		<odin:numberEdit  property="aae031"  label="待遇享受结束时间" maxlength="8" />
	   </tr>	
		 </table>
</odin:groupBox>

<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>
<odin:editgrid property="list2"  width="784" height="400"  autoFill="false"  title="未到账的数据" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz224" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="eac151" />
  <odin:gridDataCol name="aae003" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn   header="个体人员应征id" width="100" dataIndex="aaz224" editor="number" hidden="true" />
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="税号" width="150" dataIndex="eac151" editor="number" edited="false" />
	  <odin:gridColumn   header="应缴年月" width="100" dataIndex="aae003" editor="number" edited="false"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list1"  width="784" height="150"  autoFill="false"  title="医保待遇享受时间" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="ekz004" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae100" isLast="true"/>
  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn   header="人员待遇享受id" width="100" dataIndex="ekz004" editor="number" hidden="true"  edited="false"/>
	  <odin:gridColumn   header="医保小险种类型" width="100" dataIndex="eae020"  editor="select" codeType="EAE020" edited="true"/>
	  <odin:gridColumn   header="医疗人员类别" width="100" dataIndex="akc021"  editor="select" codeType="AKC021" edited="true"/>
	  <odin:gridColumn   header="享受开始时间" width="100" dataIndex="aae030" editor="number" edited="true" />
	  <odin:gridColumn   header="享受结束时间" width="100" dataIndex="aae031" editor="number" edited="true" />
	  <odin:gridColumn   header="有效标志" width="100" dataIndex="aae100"  editor="select" codeType="AAE100" edited="true"  isLast="true"/>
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




