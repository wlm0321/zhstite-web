<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业顺延</title>
<odin:head/>
<script type="text/javascript" src="BenefitProlong.js"></script>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitprolong/SaveAction.do?method=save" method="post">


<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar> 
<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">	
<tr><td>
		<odin:groupBox title="失业待遇相关信息"> 
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">								
			   <tr>	
			     <odin:textEdit property="ajc151" label="失业金"  readonly = "true"/> 				  
				 <odin:textEdit property="ajc076" label="职工医保"  /> 
				 <odin:textEdit property="ajc097" label="享受月数"  readonly = "true"size = "10%"/>        		 				
			   </tr>
			   <tr>
			     <odin:dateEdit property="eae007t" label="待遇享受开始年月" format="Y-m"  readonly = "true" />
			 	  <odin:hidden property="eae007"/>
			     <odin:dateEdit property="eae008t" label="待遇享受终止年月" format="Y-m"  readonly = "true" />  
			     <odin:hidden property="eae008"/>
			     <odin:textEdit property="eae009" label="顺延月数"   readonly = "true" size = "10%"/>   
			   </tr>
	          	<tr>
			     <odin:textEdit property="aae013" colspan="6" size="100" label="备注"   />			   
			   </tr>	             
          </table> 
      </odin:groupBox>            
		</td></tr>	
		</table>
		
		<table width="100%" align="center" >
<tr>
	<td>					
	<odin:editgrid property="list" title="未领记录" forceNoScroll="true"  width="775" height="340" >
		<odin:gridDataModel >
		   		<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ejc001"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eae007"/>
				<odin:gridDataCol name="eae008"/>
		  		<odin:gridDataCol name="month"/>
				<odin:gridDataCol name="flag" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				 <odin:gridColumn  header="选择"  dataIndex="check"  gridName="list" editor="checkbox" width="40" edited="true"  checkBoxClick="checkBoxClick" checkBoxSelectAllClick="checkBoxAll"/>
				<odin:gridColumn  header="失业证号"  dataIndex="ejc001" width="50"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>				
				<odin:gridColumn  header="身份证"  dataIndex="aae135" width="60"/>
			    <odin:gridColumn  header="待遇开始年月"  dataIndex="eae007" width="60"/>		    
			    <odin:gridColumn  header="待遇终止年月"  dataIndex="eae008" width="60"/>	
			    <odin:gridColumn  header="发放月份"  dataIndex="month" width="52"  />										
				<odin:gridColumn  header="是否顺延"        dataIndex="flag" width="40" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>
	<odin:hidden property="saveData"/>	   
	<odin:hidden property ="aac001"/>
	<odin:hidden property ="aaz159"/>	
	<odin:hidden property ="aaz001"/>	
	</odin:form>	
</odin:base>
</body>
</html>
<tags:SysCalControl/>

