<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<script type="text/javascript" src="EnterAccountbenefit.js"></script>
<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>已享受待遇人员计发</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="6"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enteraccountbenefit/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>
   		<odin:groupBox title="待遇信息">
   			<table align="center" width="100%"> 
 				<odin:tabLayOut/>
			   	<tr>
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="230"/>
			   	 	<odin:dateEdit property="aic334s" label="档案记载出生年月" required="true" onchange="aic334sDate(this)"/> 
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"  required="true" filter="aaa102 in ('20','30','22','23','24','25','26')"></odin:select>
     				<!--<odin:dateEdit property="aic162" label="退休时间"  required="true" onchange="aic162Date(this)"/>--> 
     				<odin:dateEdit property="aic162t" label="退休时间"  required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  required="true" onchange="eae007Change()"/>   
   				</tr>
   				<tr>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="eic022"/>	
	   				<odin:textEdit property="eic022y" label="&nbsp累计缴费年限" width="58" readonly="true"/>
	   				<odin:textEdit property="eic022m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="60" required="true" readonly="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="&nbsp&nbsp&nbsp&nbsp实际缴费年限"  width="60" required="true" readonly="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
	  			<tr>
					<odin:textEdit property="eic084" label="增加个人账户" readonly="true"/>
					<odin:numberEdit property="eic085" label="计发月数" readonly="true" />
					<odin:numberEdit property="eic086" label="增加账户养老金" readonly="true"/>
			   	</tr>
			   	<tr>
			   		<odin:textEdit property="eic087" label="原养老金" readonly="true" />    	   
			     	<odin:textEdit property="eic009" label="现养老金" readonly="true" />       	
			   	</tr>
			   	
			   	<tr id="hide5" style="display: none;"> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
			   		<odin:select property="eic082" label="户籍镇/街道" codeType="EAB009" size="23"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)"/>
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="5" size="74"/>	
		   		</tr> 
			</table>
		</odin:groupBox>
		<odin:groupBox title="支付信息">
			<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0"> 
				<odin:tabLayOut/>
				 <tr>
			   	 <td colspan="6">
			   	 	<table>			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
			   	 	  <tr>
					  <odin:select property="aae145"  codeType="aae145" label="&nbsp&nbsp&nbsp支付方式" value="11" required="true" filter="aaa102 in ('11')"/>
					  <td></td><td></td> 
					  <td></td><td></td>
					  </tr>			   	 	
					  </table>				
			   	 	<table id="div_table" style="display:''">			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
					 <tr>
				 		<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter="aaa102 in ('1000','2020','3000','4000','5000','6000','7000')"/>
			   	 		<odin:textEdit property="aae010" label="银行账号"   />
			   	 		<odin:textEdit property="eaz049" label="异地开户银行"/>
					 </tr>
			   	 	 </table>
			   	 </td>
			   	</tr>
			 </table>
		</odin:groupBox> 
		<odin:hidden property="aac001"/>
		<odin:hidden property="eic083"/>
					
		<table width="100%">
			<tr>
				<td width="350" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
				<td  align="left" valign="top">
					<div id="grid2"></div>
				</td>
			</tr>
		</table>

<odin:editgrid property="gridcon" applyTo="grid1" title="原待遇列表" width="378" height="250" forceNoScroll="true">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="aae019" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="gridresult" applyTo="grid2" title="现待遇列表" width="398" height="250" forceNoScroll="true">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="aae019" width="80" isLast="true"/>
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
 <tags:SysParam />

