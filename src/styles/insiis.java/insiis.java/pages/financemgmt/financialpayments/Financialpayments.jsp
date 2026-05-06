<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>财政直接支付申请书(养老)</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/financialpayments/SaveAction.do?method=save" method="post">
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存"  handler="save" isLast="true"/>
</odin:toolBar>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Financialpayments.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="selectChangeStub.js"></script>
<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		
		<tr>  
		     
			<odin:dateEdit property="eac064" label="结算年月" format="Ym"/>
			 <!--
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             --> 
             <td >
             <odin:button text="查询(<U>Q</U>)" handler ="print" />
             </td>
             <td ><odin:button text="支付信息生成(<U>S</U>)" handler ="queryChange" /></td> 
        
		</tr>
		<!--<tr>
			<odin:textEdit property="ead208s" label="支付医疗保险费"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChange" />
             </td>
			<odin:textEdit property="ead208b" label="离休干部医疗费"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChange1" />
             </td>
		</tr>-->
</table>
</div>
<div id="test2">
<table border="0" id="table2" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:textEdit property="ead208a" label="企业养老金"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChangea" />
             </td>
			<odin:textEdit property="ead208b" label="被征地人员养老金"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChangeb" />
             </td>
		</tr>
			<tr>
			<odin:textEdit property="ead208c" label="农婚知情养老金"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChangec" />
             </td>
			<odin:textEdit property="ead208d" label="企业离休两费"></odin:textEdit>
			 <td >
             <odin:button text="生成编号(<U>C</U>)" handler ="findChanged" />
             </td>
		</tr>
			<tr>
				<odin:textEdit property="ead208g" label="军转干部补贴"></odin:textEdit>
			 <td >
            	 <odin:button text="生成编号(<U>C</U>)" handler ="findChangeg" />
             </td>
				<odin:textEdit property="ead208f" label="小病包干费"></odin:textEdit>
			 <td >
          	   <odin:button text="生成编号(<U>C</U>)" handler ="findChangef" />
             </td>
		</tr>
	</table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" collapsible="true" title="支出计划编号" ></odin:groupBoxNew>

 
	<odin:gridSelectColJs name="ead209" codeType="ead209" />
	<odin:gridSelectColJs name="ead208" codeType="ead208" />
	

<odin:editgrid property="benefitList"  title="财政直接支付申请信息" width="800" height="380" autoFill="false">
<odin:gridDataModel>
  <odin:gridDataCol name="eac121" /><!-- 序号 -->
  <odin:gridDataCol name="aae140" /><!-- 险种类型 -->
  <odin:gridDataCol name="ead207" /><!-- 支出计划编号 -->
  <odin:gridDataCol name="ead208"/><!--  财政支付项目名称-->
  <odin:gridDataCol name="ead209" /><!-- 财政支付资金来源 -->
  <odin:gridDataCol name="aae009" /><!-- 银行帐号名称 -->
  <odin:gridDataCol name="aae010"/><!-- 银行帐号 -->
  <odin:gridDataCol name="eaz049"/><!-- 开户银行名称 -->
  <odin:gridDataCol name="ead210"/><!-- 财政支付申请金额 -->
  <odin:gridDataCol name="ead211"/><!--财政支付核定金额  -->
  <odin:gridDataCol name="aaa121"/><!--业务类型  -->
  <odin:gridDataCol name="aae013" isLast="true" /> <!-- 备注 -->
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="序号"  dataIndex="eac121" width="40"/> 
  <odin:gridColumn  hidden="true" header="险种类型"  dataIndex="aae140" width="80"/> 
  <odin:gridColumn  header="编号" dataIndex="ead207" width="40" edited="true" editor="text"/>
  <odin:gridColumn  header=" 项目名称 "  dataIndex="ead208" width="80" editor="select" codeType="ead208"/>
  <odin:gridColumn  header="资金来源 "  dataIndex="ead209" width="80"  editor="select" codeType="ead209"/>
  <odin:gridColumn  header="银行帐号名称 "  dataIndex="aae009" width="130"/>
  <odin:gridColumn  header="银行帐号 "  dataIndex="aae010" width="100"/>
  <odin:gridColumn  header="开户银行名称 "  dataIndex="eaz049" width="130"/>
  <odin:gridColumn  header="申请金额 "  dataIndex="ead210" width="70"/>
  <odin:gridColumn  header="核定金额 "  dataIndex="ead211" width="70" edited="true" editor="text"/>
  <odin:gridColumn  hidden="true" header=" 业务类型 "  dataIndex="aaa121" width="80" />
  <odin:gridColumn  header="备注" dataIndex="aae013" width="70" isLast="true"/>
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
		 document.all.eac064.value=SysParam.sysdate.format('Ym');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

