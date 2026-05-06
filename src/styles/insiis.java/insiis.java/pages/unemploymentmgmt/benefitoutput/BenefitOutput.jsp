<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇转出</title>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/unemploymentmgmt/benefitoutput/BenefitOutput.js"></script>
<script type="text/javascript" src="calcUnemploymentCheckStub.js"></script>
<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
<script type="text/javascript" src="calcTotalMonthsStub.js"></script>
<script type="text/javascript" src="checkUnemploymentRegStub.js"></script>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitoutput/SaveAction.do?method=save" method="post">


<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算((<U>C</U>))"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  

<odin:hidden property ="aac001"/>
<odin:hidden property ="ejc001"/>
<odin:hidden property ="eje002"/>
<odin:hidden property ="ajc059"/>
<table  border="0" align="center" width="100%"  cellpadding="0" cellspacing="0" >	
<tr><td>		
		<odin:groupBox title="转移信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">						
			  <odin:tabLayOut/>
			   <tr>			     
			    <odin:select property="eac071" label="转移性质" codeType="eac071" filter="aaa102 in('2','3')" value="2" required= "true" onchange="eac071Change"/>			      			       			     			     		      			     		
			   	<odin:select property="eje001" label="转出比例" codeType="eje001" value="1" readonly="true"/>
				<odin:textEdit property="ead184" label="登记编号" required="true"  readonly="true"/>				   						
			   </tr>
			     <tr>
			    
			   		 <odin:textEdit property="aae005" label="联系方式"  /> 
			   		 <odin:dateEdit property="ajc090" label="缴费终止年月" onchange="doChangeDate(this)" format="Y-m" />	
			   
			   	   </tr>		          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>
		
<tr><td>		
		<odin:groupBox title="对方社会保险机构信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>					  
				 <odin:textEdit property="aac080" label="开户银行"  required="true"/>
				 <odin:textEdit property="aac078" label="银行帐号" required="true"/>
			   </tr>			   
			   <tr>
			     <odin:textEdit property="eac072" label="对方社保名称" colspan="4" width="438" required="true"/> 
			     <odin:textEdit property="aae013" label="备注"/>	
			    </tr> 		          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>	
		
		
<tr><td>		
		<odin:groupBox title="转出核定信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			
			<tr>
    			<odin:textEdit property="ajc151" label="失业金标准"  readonly ="true"/>
    			<odin:textEdit property="ajc076" label="职工基本医疗"  readonly ="true"/>  
    		    <odin:textEdit property="ejc002" label="转移月数"  readonly ="true"/>
    		    	
					
			</tr>
			<tr>
				<odin:numberEdit property="ejc012" label="剩余月数"  value="0"/>	
				<odin:numberEdit property="ajc092" label="城镇工缴费月数" required="true" readonly="true" />	
			</tr>
		   <tr>	
                <odin:numberEdit property="ejc006" label="农民工缴费月数" required="true" readonly="true" />
		 	    <odin:textEdit property="ejc003" label="合计转移金额"  readonly ="true"/> 
				 	      		 				
			   </tr>	
			
					          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>
		
		<odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="缴费纪录" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="" handler="doCancel" isLast="true" />
		</odin:toolBar>

<odin:gridSelectColJs name="ejc013" codeType="ejc013" ></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="" autoFill="true" width="778" height="230" sm="checkbox"  afteredit="doCount" topBarId="btnToolBar">
<odin:gridDataModel>
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="ejc013" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" /> 
  <odin:gridDataCol name="aae041" /> 
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="ajc092" /> 

  <odin:gridDataCol name="ejc006" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  header="" dataIndex="aaz001" hidden="true" />
  <odin:gridColumn  header="缴费审核" dataIndex="ejc013"  editor="select" width="70" edited="true" codeType="ejc013" />
  <odin:gridColumn  header="单位编码" dataIndex="aab001"  editor="text" width="70" />
  <odin:gridColumn  header="单位名称" dataIndex="aab004"  editor="text" width="150"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041"  editor="text"  width="60"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042"  editor="text"  width="60"/>
  <odin:gridColumn  header="城镇工缴费月数" dataIndex="ajc092"   editor="number"  width="80"/>
  <odin:gridColumn  header="农民工缴费月数" dataIndex="ejc006" width="80"   editor="number" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
		
		
		
		
		
		
		
		
		
		</table>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

