<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>凯美纳登记</title>
<odin:head />
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="KmnReg.js"></script>
<script>
 
</script>
</head>
<body>
<odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<!--<odin:buttonForToolBar text="查询" handler="onQuery" iconCls="iconToolBarBtnQuery"/>-->
	<odin:buttonForToolBar text="通过" handler="tongguo" iconCls="iconToolBarBtnSave"/>	
	<odin:buttonForToolBar text="不通过" handler="butongguo" iconCls="iconToolBarBtnAdd" isLast="true" />	
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/kmnreg/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz237ff"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<odin:hidden property="flag"/>
<odin:hidden property="flagname"/>
<odin:hidden property="aaz237"/>
<odin:hidden property="akc021"/>
<odin:hidden property="eae020"/>
<odin:hidden property="aae100"/>
<odin:hidden property="mode" value='3'/>
<odin:hidden property="rizhi"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="信息输入" width="778">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:select property="aae016ff" label="是否审核" value='0' data="['1','是'],['0','否']"></odin:select>
			<td><odin:button handler="selekc44f" text="查询"></odin:button></td>
   		</tr>
	</table>
	</odin:groupBox>
  </td>  
</tr>	
</table>

<odin:toolBar property="ToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <!-- odin:separator  -->
	  <!-- odin:buttonForToolBar text="校验" handler="checkPersonBatch" -->
	  <odin:separator />
	 <odin:buttonForToolBar text="确定" handler="setaaz237ff"   isLast="true"  ></odin:buttonForToolBar> 
	</odin:toolBar> 
<odin:editgrid property="kc44f" title="待审核列表" rowDbClick="openToStop" 
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false" topBarId="ToolBar"> 
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check" />
	<odin:gridDataCol name="zhuangtai" />
	<odin:gridDataCol name="aaz237f" />
	<odin:gridDataCol name="aac001f" />
	<odin:gridDataCol name="eac001f" />
	<odin:gridDataCol name="aac003f" />
	<odin:gridDataCol name="aae135f" />
	<odin:gridDataCol name="aae030f" />
	<odin:gridDataCol name="aae031f" />
	<odin:gridDataCol name="eke007f" />
  	<odin:gridDataCol name="eke008f" />
  	<odin:gridDataCol name="aae013f" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" gridName="kc44f" dataIndex="check" width="30" editor="checkbox"  edited="true"/>
  	<odin:gridColumn  header="待遇登记ID" width="160" dataIndex="aaz237f" hidden="true" />
    <odin:gridColumn  header="人员ID" width="80" dataIndex="aac001f" hidden="true"/>
    <odin:gridColumn  header="状态" width="60" dataIndex="zhuangtai" />
    <odin:gridColumn  header="社保编码" width="80" dataIndex="eac001f" editor="text" edited="true" />
    <odin:gridColumn  header="姓名" width="60" dataIndex="aac003f" />
    <odin:gridColumn  header="身份证" width="150" dataIndex="aae135f" />
   	<odin:gridColumn  header="开始时间" width="80" dataIndex="aae030f" />
   	<odin:gridColumn  header="结束时间" width="80" dataIndex="aae031f" />
    <odin:gridColumn  header="单日限额" width="60" dataIndex="eke007f" />
	<odin:gridColumn  header="支付总额限定额度" width="120" dataIndex="eke008f"  />
	<odin:gridColumn  header="备注" width="150" dataIndex="aae013f" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>


<odin:editgrid property="kc44" title="本次凯美纳登记信息" rowDbClick="openToStop" 
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz237" />
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aac003" />
	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="aae100f" />
	<odin:gridDataCol name="eke007" />
  	<odin:gridDataCol name="eke008" />
  	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="待遇登记ID" width="160" dataIndex="aaz237" hidden="true" />
    <odin:gridColumn  header="人员ID" width="80" dataIndex="aac001" hidden="true"/>
    <odin:gridColumn  header="社保编码" width="80" dataIndex="eac001" editor="text" edited="true" />
    <odin:gridColumn  header="姓名" width="60" dataIndex="aac003" />
    <odin:gridColumn  header="身份证" width="150" dataIndex="aae135" />
   	<odin:gridColumn  header="开始时间" width="80" dataIndex="aae030" />
   	<odin:gridColumn  header="结束时间" width="80" dataIndex="aae031" />
    <odin:gridColumn  header="单日限额" width="60" dataIndex="eke007" />
	<odin:gridColumn  header="支付总额限定额度" width="120" dataIndex="eke008"  />
	<odin:gridColumn  header="审核状态" width="120" dataIndex="aae100f"  />
	<odin:gridColumn  header="备注" width="150" dataIndex="aae013" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
	//document.all.ake001.value='x26010101400t001';
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>


