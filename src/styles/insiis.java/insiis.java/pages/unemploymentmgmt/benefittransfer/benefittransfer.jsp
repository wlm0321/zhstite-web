<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费记录转出</title>
<script type="text/javascript" src="benefittransfer.js"></script>
<script type="text/javascript" src="calcTotalMonthsStub.js"></script>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="4"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />

<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefittransfer/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  

<odin:hidden property ="aac001"/>
<odin:hidden property ="ejc001"/>
<odin:hidden property ="eje002"/>
<odin:hidden property ="ajc059"/>
<odin:hidden property ="saveData"/>
<table  border="0" align="center" width="100%"  cellpadding="0" cellspacing="0" >	
	
	<tr><td>		
		<odin:groupBox title="转移信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">						
			  <odin:tabLayOut/>
			   <tr>			     
			    <odin:select property="eac071" label="转移性质" codeType="eac071" filter="aaa102 in('2','3','7')" value ="2"  />			      			       			     			     		      			     		
				<odin:textEdit property="eac072" label="对方社保机构名称" /> 

			   						
			   </tr>
			    <tr>
			   		 <odin:dateEdit property="ajc090" label="缴费终止年月"  format="Y-m" /> 
			   		 <odin:dateEdit property="aaa" label="转移时间"   format="Y-m-d" /> 
			   		 
			    </tr>
			    <tr>
			    	<odin:textEdit property="aae013" label="备注" />
			    </tr>				          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>




	<tr><td>			


<odin:gridSelectColJs name="ejc013" codeType="ejc013" ></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="转出纪录" autoFill="true" width="778" height="230" sm="checkbox"  afteredit="doCount" topBarId="btnToolBar">
<odin:gridDataModel>
  <odin:gridDataCol name="check"/>	
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="ejc013" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" /> 
  <odin:gridDataCol name="aae041" /> 
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="ajc092" /> 
  <odin:gridDataCol name="ejc006" />
  <odin:gridDataCol name="aaa101" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  header="" gridName="gridItem" width="30" dataIndex="check"    checkBoxClick="checkBoxClick"         editor="checkbox" edited="true" />
  <odin:gridColumn  header="" dataIndex="aaz001" hidden="true" />
  <odin:gridColumn  header="缴费审核" dataIndex="ejc013"  editor="select" width="70" edited="true" codeType="ejc013" />
  <odin:gridColumn  header="单位编码" dataIndex="aab001"  editor="text" width="70" />
  <odin:gridColumn  header="单位名称" dataIndex="aab004"  editor="text" width="150"/>
  <odin:gridColumn  header="缴费开始年月" dataIndex="aae041"  editor="text"  width="60"/>
  <odin:gridColumn  header="缴费终止年月" dataIndex="aae042"  editor="text"  width="60"/>
  <odin:gridColumn  header="城镇工缴费月数" dataIndex="ajc092"   editor="number"  width="80"/>
  <odin:gridColumn  header="农民工缴费月数" dataIndex="ejc006" width="80"   editor="number" />
   <odin:gridColumn  header="转移记录" dataIndex="aaa101" width="80" isLast="true"/>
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

</odin:form>

<script>
	Ext.onReady(function(){		
		var bbb=SysParam.sysdate
		document.all.aaa.value=bbb.format('Y-m-d'); 					
	});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>
 <tags:SysParam />

