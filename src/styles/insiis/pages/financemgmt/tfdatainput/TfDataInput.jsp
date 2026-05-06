<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>退费数据导入</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="TfDataInput.js"></script>
</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(com.insigma.siis.local.util.DateUtil.addDays(s.getSysdate(),0));
%>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏"  handler="clear" />
	<odin:buttonForToolBar  text="查询"  handler="query" />
	<odin:buttonForToolBar  text="导出"  handler="expPersonInfo" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存" isLast="true" iconCls="iconToolBarBtnSave" handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/tfdatainput/SaveAction.do?method=save" method="post">

<div id="test1">
 <odin:groupBox title="录入信息">
<table>
     <tr>
  		<odin:hidden property="aac001s"/>
  	</tr>
  	<tr>
  		<odin:select property="aae008"  label="开户行" required="true" codeType="aae008"/>
  		<odin:textEdit property="aae009" label="开户名" required="true" colspan="2"/>
  		<odin:textEdit property="aae010" label="银行账号" required="true" colspan="3"/>
  	</tr>
  	<tr>
  	   <odin:numberEdit property="aae022"  required="true" onblur="doSum()" label="个人金额"></odin:numberEdit>
  	   <odin:numberEdit property="aae020"  required="true" onblur="doSum()"  label="单位金额"></odin:numberEdit>
  	   <odin:numberEdit property="aae058"  required="true" label="总金额"></odin:numberEdit>
  	</tr>
  	<tr>
  	   <odin:select property="aab301" required="true" label="统筹区" codeType="AAB301" filter="aaa102 in ('330402','330411','330403')"></odin:select>
  	</tr>

  </table>
   </odin:groupBox> 
   
<odin:groupBox title="查询条件">

   <table>
  	<tr>
  		<odin:select property="aae008s"  label="开户行"  codeType="aae008"/>
  		<odin:textEdit property="aae009s" label="开户名"   colspan="2"/>
  		<odin:textEdit property="aae010s" label="银行账号"  colspan="3"/>
  	</tr>
  	<tr>
  	   <odin:numberEdit property="aae058s"  label="总金额"></odin:numberEdit>
  	    <odin:select property="aab301s"  label="统筹区" codeType="AAB301" filter="aaa102 in ('330402','330411','330403')"></odin:select>
  	</tr>

  </table>

</odin:groupBox>
  
</div>

         <odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:editgrid  property="gird2"   title="查询结果数据" width="800" height="320" pageSize="100" bbarId="PageToolBar"  url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae008"/>
				<odin:gridDataCol name="aae009"/>
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="aae022" type="float"/>
				<odin:gridDataCol name="aae020" type="float"/>
				<odin:gridDataCol name="aae058" type="float"/>
				<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="aae036"/>
				<odin:gridDataCol name="ead185"  isLast="true"/>		
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="gird2"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
				<odin:gridColumn header="开户行"  width="30" dataIndex="aae008" editor="select" codeType="aae008" />
				<odin:gridColumn header="开户名称" width="50" dataIndex="aae009"  />
				<odin:gridColumn header="银行账号" width="50" dataIndex="aae010"  />
				<odin:gridColumn header="个人金额" width="40" dataIndex="aae022"  />
				<odin:gridColumn header="单位金额" width="40" dataIndex="aae020" />
				<odin:gridColumn header="总金额" width="40" dataIndex="aae058" />
				<odin:gridColumn header="经办人" width="30" dataIndex="aae011" />
				<odin:gridColumn header="经办时间" width="50" dataIndex="aae036" />
				<odin:gridColumn header="支付时间" width="30" dataIndex="ead185"  isLast="true"  />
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
<tags:SysCalControl/>

