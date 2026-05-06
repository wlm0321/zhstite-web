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
	<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<!--<odin:buttonForToolBar text="查询" handler="onQuery" iconCls="iconToolBarBtnQuery"/>-->
	<odin:buttonForToolBar text="修改" handler="doChange" iconCls="iconToolBarBtnSave"/>	
	<odin:buttonForToolBar text="删除" handler="doDelete" iconCls="iconToolBarBtnRemove"/>
	<odin:buttonForToolBar text="记录" handler="doSave" iconCls="iconToolBarBtnAdd" isLast="true" />	
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/kmnreg/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<odin:hidden property="flag"/>
<odin:hidden property="flagname"/>
<odin:hidden property="aaz237"/>
<odin:hidden property="akc021"/>
<odin:hidden property="eae020"/>
<odin:hidden property="mode" value="2"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="信息输入" width="778">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<td>
           		<odin:dateEdit property="aae030" onkeydown="doTab(this)" onblur="doTime(this)" format="Y-m-d" label="开始日期" size="10"  />
           	</td>
           	<td colspan="3">
           		<table>
           			<tr>
            	<odin:dateEdit property="aae031" onkeydown="doTab(this)" onblur="doAae031(this)" format="Y-m-d" label="结束日期" size="13"/>
   		    	<odin:textEdit property="eke007" label="单日限额" value="394" size="10" />
           			</tr>
           		</table>
   		    </td>
		</tr>
		<tr>
			<td>
	   		    <odin:textEdit property="eke008" label="支付总额限定额度" value="60000" size="13"/>
			</td>
			<td >
			    <odin:textEdit property="aae013" label="备注" width="500" colspan="2" />
			</td>
   		</tr>
	</table>
	</odin:groupBox>
  </td>  
</tr>	
</table>

<odin:editgrid property="kc44" title="人员凯美纳登记信息" rowDbClick="openToStop" 
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="zhuangtai" />
	<odin:gridDataCol name="aaz237" />
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aac003" />
	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="eke007" />
  	<odin:gridDataCol name="eke008" />
  	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="待遇登记ID" width="160" dataIndex="aaz237" hidden="true" />
    <odin:gridColumn  header="人员ID" width="80" dataIndex="aac001" hidden="true"/>
    <odin:gridColumn  header="社保编码" width="80" dataIndex="eac001" editor="text" edited="true" />
    <odin:gridColumn  header="状态" width="60" dataIndex="zhuangtai" />
    <odin:gridColumn  header="姓名" width="60" dataIndex="aac003" />
    <odin:gridColumn  header="身份证" width="150" dataIndex="aae135" />
   	<odin:gridColumn  header="开始时间" width="80" dataIndex="aae030" />
   	<odin:gridColumn  header="结束时间" width="80" dataIndex="aae031" />
    <odin:gridColumn  header="单日限额" width="60" dataIndex="eke007" />
	<odin:gridColumn  header="支付总额限定额度" width="120" dataIndex="eke008"  />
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


