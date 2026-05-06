<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
   <title>邮寄/银行卡名单打印</title>
<odin:head /> 
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="mailaddressprint.js"></script>

<script type="text/javascript" src="saveStub.js"></script>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
<odin:fill/>
<odin:buttonForToolBar    text="打印(<U>S</U>)"    handler="save1" iconCls="iconToolBarBtnSave"/>  
<odin:buttonForToolBar    text="查询(<U>S</U>)"    handler="onQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
 <br><br>
<odin:groupBox title="输入查询条件">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
<tr>
	 <td colspan="3">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="ake010bg" label="结算时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doake010(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
   	 <odin:select property="aae145" codeType="aae145" label="支付方式" required="true" size="12" filter=" aaa102   in ('11','12') " onchange="cl" />
           <odin:select property="eae020" label="&nbsp;险种"     data="['20', '统帐'] ,['29', '单统'],['27', '老办法']  " size="10" colspan="1"/>
				
	</tr>	
 			 
	 
					<tr>
 
			   	      
					</tr>
		 

</table>
	</odin:groupBox>
		<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	
		        
		</odin:toolBar>
	<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="邮寄支付信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	
 
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	     <odin:gridDataCol name="eac016"/>
	    <odin:gridDataCol name="eac014"/>
	    <odin:gridDataCol name="eac015"/>
	    <odin:gridDataCol name="beizhu"/>
	    <odin:gridDataCol name="sbzf"/>
	    <odin:gridDataCol name="youfei"/>
	    <odin:gridDataCol name="aac003"/>
	     <odin:gridDataCol name="ake010"/>
	      
		
	   <odin:gridDataCol name="eac001" isLast="true" />
        </odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		 <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"/>
		    
		    <odin:gridColumn  header="社保编号" dataIndex="eac001"    width="100"/>
		  <odin:gridColumn  header="金额" dataIndex="sbzf"  width="100"/>
		  <odin:gridColumn  header="邮编" dataIndex="eac016"  width="100"/>
		  <odin:gridColumn  header="收款人姓名" dataIndex="eac014"  width="100"/>
		  <odin:gridColumn  header="收款人地址" dataIndex="eac015"  width="200"/>
		  <odin:gridColumn  header="备注" dataIndex="beizhu"  width="100"/>
		  <odin:gridColumn  header="邮费" dataIndex="youfei"  width="100"    />
		  <odin:gridColumn  header="结算时间" dataIndex="ake010"  width="150"  isLast="true" />

		</odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
	</odin:editgrid> 
		<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	
		        
		</odin:toolBar>
	
		<odin:editgrid property="grid2"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="银行卡支付信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	
 
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	       <odin:gridDataCol name="sbzf"/>
	      <odin:gridDataCol name="aae009"/>
	      <odin:gridDataCol name="aae010"/>
	      <odin:gridDataCol name="beizhu"/>
	      <odin:gridDataCol name="youfei"/>
	      <odin:gridDataCol name="aac003"/>
	      <odin:gridDataCol name="ake010"/>
	      
		
	   <odin:gridDataCol name="eac001" isLast="true" />
        </odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		    <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"/>
	 	    <odin:gridColumn  header="社保编号" dataIndex="eac001"    width="100"/>
	       <odin:gridColumn  header="金额" dataIndex="sbzf"  width="100"/>
		  <odin:gridColumn  header="银行账户名称" dataIndex="aae009"  width="150"/>
		  <odin:gridColumn  header="银行账号" dataIndex="aae010"  width="150"/>
		   
		  <odin:gridColumn  header="备注" dataIndex="beizhu"  width="150"/>
		  <odin:gridColumn  header="手续费" dataIndex="youfei"    width="100"/>
         <odin:gridColumn  header="结算时间" dataIndex="ake010"  width="150"  isLast="true" />

		</odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
	</odin:editgrid>
   
		
 
 
<script>
	Ext.onReady(function(){			
		 setTimeout(Ext.getCmp('grid1').hide(),100);
		 setTimeout(Ext.getCmp('grid2').hide(),100);
	});
</script>
</odin:base>


<script>
 
</script>
</body>
</html>


