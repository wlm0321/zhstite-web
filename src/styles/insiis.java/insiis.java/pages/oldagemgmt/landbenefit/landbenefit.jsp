<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<script type="text/javascript" src="landbenefit.js"></script>
<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
<script type="text/javascript" src="calcBenefitStub.js"></script>
<script type="text/javascript" src="searchaae010Stub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/insuredmgmt/alertretire/checkTradeRepeadStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>                                                               
<odin:base>                                                    
<br><table><tr><td height="6"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/landbenefit/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>
   		<odin:groupBox title="待遇信息">
   			<table align="center" width="100%"> 
 				<odin:tabLayOut/>
 				 <tr>
		   			<td></td><td id="hide1" style="display: '';"><odin:checkbox property="flag" label="是否预发" onclick="flagOncheck()"/></td>	
		   			<td></td><td></td><td></td><td></td>
		   		</tr>
			   	<tr>
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="230"/>
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"  required="true" value='20'></odin:select>
     				<!--<odin:dateEdit property="aic162" label="退休时间"  required="true" onchange="aic162Date(this)"/>--> 
     				<odin:dateEdit property="aic162t" label="退休时间"  required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:hidden property="aic162"/>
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
   					<odin:textEdit property="eic110" label="原养老金" value ="0" readonly="true" />
   					<td colspan="2"><table><tr>
   					<odin:hidden property="eac304" />
   					<odin:textEdit property="eac304y" label="知青下乡年限" width="60" required="true" readonly="true"/>
   					<odin:textEdit property="eac304m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
   					</tr></table></td>
   					<td></td><td></td>
   				</tr>

			   	<tr>    	   
			     	<odin:textEdit property="eic112" label="发放养老金" value ="0" readonly="true" /> 
			        <odin:textEdit property="eac062" label="补发月数" value ="0" readonly="true" /> 
			      	<odin:textEdit property="eac063" label="补发金额" value ="0" readonly="true" />		       	
			   	</tr>
			   	<tr>
					<odin:textEdit property="aic165" label="帐户储存额" value ="0" readonly="true"/>
					<odin:numberEdit property="eic006" label="个人部分"  value ="0" readonly="true" />
					<odin:numberEdit property="aic167" label="个人缴费所占比例" value ="0" readonly="true"/>
			   	</tr>
			   	<tr> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
			   		<td></td><td></td>
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="4" size="74"/>
		   			<odin:select property="eac310" label="是否延缴" codeType="eac310" size="23"/>	
		   		</tr> 
			</table>
		</odin:groupBox>
		<odin:groupBox title="原退休信息">
   			<table align="center" width="100%"> 
 				<odin:tabLayOut/>
   				<tr>
   					<td colspan="4"><table><tr>
   					<odin:textEdit property="aab001o" label="&nbsp;&nbsp;单位编码" readonly="true" size="23" />
					<odin:textEdit property="aab004o" label="&nbsp;" readonly="true" size="43" />
   					</tr></table></td>
					<td colspan="2"><table><tr>
	   				<odin:textEdit property="eic022oy" label="&nbsp累计缴费年限" width="58" readonly="true"/>
	   				<odin:textEdit property="eic022om" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
				</tr>
   				<tr> 
     				<odin:dateEdit property="aic162o" label="退休时间" format="Ym"  readonly="true"/>
     				<odin:dateEdit property="eae007o" label="待遇享受开始年月" format="Ym"  readonly="true"/> 
     				<odin:select property="eac115o" label="征地人员类型" codeType="EAC115" size="23" filter=" aaa102 in ('1','2')" readonly="true"/>  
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
		
		<odin:hidden property="aaz159"/>
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac004"/>
		<odin:hidden property="aac006"/>
		<odin:hidden property="aae140"/>
   		<odin:hidden property="iaa1data"/>
   		<odin:hidden property="iaa1resultdata"/>
   		<odin:hidden property="eie001"/>
   		<odin:hidden property="aic166"/>
   		<odin:hidden property="eie002"/>
   		<odin:hidden property="aic164"/>
   		<odin:hidden property="params"/>
   		<odin:hidden property="eae032"/>
   		<odin:hidden property="eae033"/>
   		<odin:hidden property="eac048"/>
   		<odin:hidden property="aaz001s"/>
   		<odin:hidden property="eic009"/>
   		
   		<table width="100%">
   			<tr id="hide" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid4"></div></td>
			</tr>
			<tr>
				<td width="350" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
				<td  align="left" valign="top">
					<div id="grid2"></div>
				</td>
			</tr>
			<tr>
				<td colspan="6"><div id="grid3"></div></td>
			</tr>
		</table>
		
<odin:grid property="list3" applyTo="gridDiv_grid4" title="待遇项目组成" forceNoScroll="true" width="775" height="360">
<odin:gridDataModel>
  <odin:gridDataCol name="xmzc" />
  <odin:gridDataCol name="xmmc"/>
  <odin:gridDataCol name="lbfjf"/>
  <odin:gridDataCol name="xbfjf"/>
  <odin:gridDataCol name="llbfjf" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目组成" dataIndex="xmzc" width="100" />
  <odin:gridColumn  header="项目名称" dataIndex="xmmc" width="200" />
  <odin:gridColumn  header="老办法计发" dataIndex="lbfjf" width="100" />  
  <odin:gridColumn  header="新办法计发" dataIndex="xbfjf" width="100" />  
  <odin:gridColumn  header="老老办法计发" dataIndex="llbfjf" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:grid>
		
<odin:editgrid property="list" applyTo="grid1" counting="true" grouping="true" groupCol="hz" title="军龄项目" width="378" height="250" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="aae019" width="80" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list1" applyTo="grid2" counting="true" grouping="true" groupCol="hz"title="被征地项目" width="398" height="250" forceNoScroll="true" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="aae019" width="80" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list2"  title="结果列表" applyTo="grid3" counting="true" grouping="true" groupCol="hz" width="780" height="300" forceNoScroll="true" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="待遇项目代码" width="80" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="160" />  
  <odin:gridColumn  header="金额" dataIndex="aae019" width="80" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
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

