<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="ylydzrsh.js"></script>
<script type="text/javascript" src="getMedTransinApplyReasonStub.js"></script>
<script type="text/javascript" src="checkPersonMedicalInsureStateStub.js"></script>
<script type="text/javascript" src="checkPersonIsMedicalTransferOrNotStub.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>
<script type="text/javascript" src="saveSIInfoStub.js"></script>
<script type="text/javascript" src="getzyd12Stub.js"></script>
<script type="text/javascript" src="getzyd01Stub.js"></script>
<script type="text/javascript" src="get2zyd01Stub.js"></script>
<script type="text/javascript" src="getgridStub.js"></script>

<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="直接办结(<u>S</u>)" handler="zjsave" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="checkPersonTransinState" onPersonCleared=""/>

<odin:form action="/com/insigma/siis/local/module/xianshangylzy/ybzr/SaveAction.do?method=save">
<table width="100%" > 
<tr>

    <td>
	    <odin:groupBox title="查询条件"> 
	        <table>
		      <tr>
		         <td>
			        <odin:textEdit property="aga001"  label="权力事项流水号" />  
		         </td>
		         
			  </tr>
		  </table>
	    </odin:groupBox>
	</td>
</tr>   
<tr>
	<td>
		<odin:groupBox title="转入信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:select property="eac071"  label="转移类型" codeType="EAC071" value="0" filter="aaa102>=0 and aaa102<=1" required="true"/>
			     <odin:textEdit property="aac077"   label="对方社保机构名称" maxlength="100"/>
			     <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="100" />		     
			   </tr>
			   <tr>
			     <odin:textEdit property="eac073"  label="对方开户名"   maxlength="100"/>
                 <odin:textEdit property="aac080"  label="对方开户银行名称"  />
                 <odin:textEdit property="aac078"  label="对方银行帐号"  maxlength="25" onchange="check()" />
			   </tr>			   
			   <tr>
			     <odin:numberEdit property="aae033"  label="缴费截至时间" maxlength="8" onchange="doChangeDate()"/>
			     <odin:textEdit property="aae200"  label="视同缴费月数" maxlength="3" required="true" value="0" onchange="check()"/>
                 <odin:textEdit property="aae201"  label="实际缴费月数" maxlength="3" required="true" value="0" onchange="check()"/>                
			   </tr>			   
			   <tr>
			     <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160" filter="aaa102 in('30','31')" value="31"/>  
			     <odin:textEdit property="akc111"  label="医疗基金总额" maxlength="16" required="true"  onchange="check()" value="0"/>             
			   <odin:textEdit property="aac079"  label="对方邮编" maxlength="6" onchange="check()"/>	     
			  </tr>
			  
			   <tr>
			   	<odin:numberEdit property="aae080" label="转入时间" required="true"  maxlength="6" onchange="doChange80()" />
			     <odin:textEdit property="aae013"  label="备注(原参保地手册号)" maxlength="100"/>
			     <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz159"/>
			     <odin:hidden property="ead137"/>
			     <odin:hidden property="aaz308_7106"/>
			     <odin:hidden property="zhij"/>
			   </tr>
			   <tr>
			   <odin:textEdit property="bzryy"  label="不转入原因备注"/>
			   </tr>
			   
		  </table>
		  
		</odin:groupBox>                   		
	</td>	
	
</tr>
<tr>
    <td>
	    <odin:groupBox title="跑一次信息表"> 
	        <table>
		      <tr>
		         <td>
		            <a id="urlaaa" href="#" target="_blank" >跑一次转入信息表1</a>
			        <odin:textEdit property="b1dz"  label="表1地址" width="400" />  
		         </td>
		         
			  </tr>
			  <tr>
			     <td>
		         	<a id="urlbbb" href="#" target="_blank" >跑一次转入信息表2</a>
			     	<odin:textEdit property="b2dz"  label="表2地址" width="400"  />
		         </td>
			  </tr>
		  </table>
	    </odin:groupBox>
	</td>
</tr>
</table>

<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费工资档案(年份从小到大一行一行增加)" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAddAccount" />
	<odin:buttonForToolBar text="减少" handler="doCancelAccount" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountin" width="784" height="320" topBarId="btnToolBar" autoFill="false" title="时间格式为YYYYMM" >
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="aae041" />
				<odin:gridDataCol name="aae042" isLast="true"/>
				
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="统筹区编码" width="120" dataIndex="aaa027" maxLength="6" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true"/>
				<odin:gridColumn header="应缴开始时间" width="120" dataIndex="aae041" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true" format="Ym"/>
				<odin:gridColumn header="应缴结束时间" width="120" dataIndex="aae042" edited="true" editor="text" renderer="gridEdit" selectOnFocus="true" format="Ym" isLast="true"/>
				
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
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    document.all.aga001.value='<%=request.getParameter("aga001")%>';
	    var aga001=document.all.aac001.value;
	    if(aga001!="null"&&aga001!=""){
	    query();	
	    }else{
	    document.all.aga001.value='';
	    }
	});
</script> 

</body>
</html>
<tags:SysParam/>

