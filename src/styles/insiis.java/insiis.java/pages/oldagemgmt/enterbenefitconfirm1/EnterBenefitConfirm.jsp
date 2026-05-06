<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="EnterbenefitConfirm.js"></script>
<script type="text/javascript" src="calcBenefitStub.js"></script>
<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
<script type="text/javascript" src="checkReCalcStub.js"></script>
<script type="text/javascript" src="retrieveCalcRuleStub.js"></script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业养老待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterbenefitconfirm/SaveAction.do?method=save" method="post">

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
			   	 	<tags:BasicCorpInfoSimple required="true" dispWidth="253"/>
			   	
			   	 	<odin:select property="eac0481" codeType="eac048" label="事业人员类别" value="0" required="true"/>
			   	 	
			     	
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别"  required="true"></odin:select>
     				<odin:dateEdit property="aic162" label="退休时间"  required="true" onchange="aic162Date(this)"/> 
     				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  required="true" onchange="eae007Change()"/>   
   				</tr>
   				<tr>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="aae200" />
	   				<odin:textEdit property="aae200y" label="视同缴费年限" width="58" required="true"/>
	   				<odin:textEdit property="aae200m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
	   				</tr></table></td>   				 
	   				<odin:hidden property="aae201" />
	   				<td colspan="2"><table><tr>
	   				<odin:textEdit property="aae201y" label="实际缴费年限"  width="60" required="true"/>
	   				<odin:textEdit property="aae201m" label="&nbsp年"  width="50" /><td style="font:12px">月</td>
	   				</tr></table></td>
	   				<td colspan="2"><table><tr>
	   				<odin:hidden property="eae027"/>	
	   				<odin:textEdit property="eae027y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp中断年限" width="65" required="true"/>
	   				<odin:textEdit property="eae027m" label="&nbsp年" width="50" required="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   				</tr>
   				<tr>
   					<odin:select property="aaa152" label="军转级别" codeType="aaa152" required="true"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aac022" />
   					<odin:textEdit property="aac022y" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp军龄" width="58" required="true"/>
   					<odin:textEdit property="aac022m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="aae203" />
   					<odin:textEdit property="aae203y" label="&nbsp&nbsp&nbsp&nbsp军龄折算年限" width="65" required="true"/>
   					<odin:textEdit property="aae203m" label="&nbsp年" width="50" /><td style="font:12px">月</td>
   					</tr></table></td>
   				</tr>
   				<tr id="hide" style="display:none">
   					<odin:select property="aac019" label="特殊工种类型"  codeType="aac019" required="true" width="143"/>
   					<td colspan="2"><table><tr>
   					<odin:hidden property="eac065"/>
   					<odin:textEdit property="eac065y" label="特殊工种年限" width="58" required="true" />
   					<odin:textEdit property="eac065m" label="&nbsp年" width="50"  /><td style="font:12px">月</td>
   					</tr></table></td>
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="aae204"/> 
	   				<odin:textEdit property="aae204y" label="特殊工种折算年限" width="65" required="true" /> 
	   				<odin:textEdit property="aae204m" label="&nbsp年" width="50" /><td style="font:12px">月</td> 
	   				</tr></table></td>  					
   				</tr>
			   	<tr> 			   		
			   		<odin:select property="aaa154" label="荣誉级别" codeType="aaa154" required="true"/>
			   		<odin:dateEdit property="aac054" label="荣誉时间"  onchange="aac054Date(this)"/>			   	   	   	   							   	   	      
   					<td colspan="2"><table><tr>
	   				<odin:hidden property="ekc002"/> 
	   				<odin:textEdit property="ekc002y" label="累计医保缴费年限" width="65" required="true" readonly="true"/> 
	   				<odin:textEdit property="ekc002m" label="&nbsp年" width="50" /><td style="font:12px">月</td> 
	   				</tr></table></td>        
			   	</tr>		   	
			   	<tr>    	   
			       	<odin:textEdit property="eic009" label="核定养老金" readonly="true"/> 
			       	<odin:textEdit property="eac062" label="补发月数" readonly="true"/>
			       	<odin:textEdit property="eac063" label="补发金额" readonly="true"/>			       	
			   	</tr>
			   	<tr> 
			   					       	    	
			       	<odin:select property="eac048" codeType="eac048" label="低保标志" value="0" required="true"/>
			       <odin:textEdit property="aae006" label="长期生活地" required="true"/>  
			       	<odin:dateEdit property="aac007" label="参加工作日期" onchange="aac007Date(this)" />    
			   	</tr>
			    <tr style="display:none">       
			       	<odin:textEdit property="aae005" label="联系电话"/>
				   	<odin:textEdit property="eac101" label="手机"/> 	
				   	<odin:textEdit property="aae006" label="联系地址"/>       	
			   	</tr>
			   	<tr>
			   		<odin:textEdit property="eic010" label="审批表编号" />			   		
					<odin:textEdit property="aic165" label="个人帐户储存额" readonly="true"/>
			   		<odin:dateEdit property="aac021" label="参加革命工作日期" onchange="aac021Date(this)"/> 
			   	</tr>
			   	<tr>
			   		<odin:textEdit property="aae013" label="备注" colspan="5" size="78"/>	
			   		<td><odin:checkbox property="flag" label="是否预发" /></td>		   		
			   	</tr>
			   	
			   	
 				<tr id="hide2" style="display: none;">
	     			<odin:select property="aac014" label="专业技术职务" codeType="AAC014" size="24"/>
	   	 			<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" size="24"/> 
	     			<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" size="24"/>  
	  			</tr>
	  			<tr id="hide1" style="display: none;">
 					<odin:textEdit property="eac113" label="籍贯"/>
					<td></td><td></td>
  					<td></td><td></td>					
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
					  <odin:select property="aae145"  codeType="aae145" label="&nbsp&nbsp&nbsp支付方式" required="true" onchange="divChange" filter="aaa102 in ('1','2','3','4')"/>
					  <td></td><td></td> 
					  <td></td><td></td>
					  </tr>			   	 	
					  </table>				
			   	 	<table id="div_table" style="display:none">			   	 	
			   	 	<odin:tabLayOut></odin:tabLayOut>
					<tr>
				 		<odin:select property="aae008" codeType="aae008" label="&nbsp&nbsp&nbsp&nbsp发放银行" size="24"/>
			   	 		<odin:textEdit property="aae010" label="银行账号"  onchange="findaae010(this)" />
			   	 		<td ></td><td ></td>
					</tr>
			   	 	 </table>
			   	 	 <table id="div_table2" style="display:none">
			   	 	 <odin:tabLayOut></odin:tabLayOut>
			   	 	 <tr >
				 		<odin:textEdit property="eaz049" label="开户银行名称"/>
			   	 		<odin:textEdit property="aae009" label="银行账户名称"/>
			   	 		<td ></td><td ></td> 
					</tr>
			   	 	 </table>
					 <table id="div_table1" style="display:none">
					 <odin:tabLayOut></odin:tabLayOut>
					<tr >	
			   		<odin:textEdit property="eac014" label="&nbsp&nbsp收款人姓名" />	
			   		<odin:textEdit property="eac016" label="邮政编码" />	   		
				   	<odin:textEdit property="eac015" label="联系地址" />
			   		</tr>
					 </table>
			   	 </td>
			   	</tr>
			 </table>
		</odin:groupBox> 
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac004"/>
   		<odin:hidden property="iaa1data"/>
   		<odin:hidden property="iaa1resultdata"/>
   		<odin:hidden property="eie001"/>
   		<odin:hidden property="aic166"/>
   		<odin:hidden property="aic167"/>
   		<odin:hidden property="eie002"/>
   		<odin:hidden property="aic164"/>
   		<odin:hidden property="params"/>
   		<odin:hidden property="eae032"/>
   		<odin:hidden property="eae033"/>
   		
   				
		<table width="100%">
			<tr>
				<td width="350" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
				<td  align="left" valign="top">
					<div id="grid2"></div>
				</td>
			</tr>
			<tr id="hide9" style="display: none;">
				<td colspan="6"><div id="gridDiv_grid2"></div></td>
			</tr>
			<tr>
				<td colspan="6"><div id="gridDiv_grid3"></div></td>
			</tr>
			
			
			
			
		</table>

<odin:editgrid property="gridcon" applyTo="grid1" title="条件列表" width="378" height="250">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="eia005"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="规则编码" width="100" dataIndex="eia004" />
  <odin:gridColumn  header="规则名称" dataIndex="eia005" editor="text" edited="false" width="200" />  
  <odin:gridColumn  header="输入值" dataIndex="eia008" editor="text" width="100" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:editgrid property="gridresult" applyTo="grid2" title="结果列表" width="398" height="250">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="aaa036"/>
  <odin:gridDataCol name="aaa037"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="待遇项目代码" width="100" dataIndex="aaa036" />
  <odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="200" />  
  <odin:gridColumn  header="金额" dataIndex="eia008" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:grid property="griddata" applyTo="gridDiv_grid2" title="计算过程参数" forceNoScroll="true" width="775" height="340">
<odin:gridDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="eia005"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="规则编码" width="100" dataIndex="eia004" />
  <odin:gridColumn  header="规则名称" dataIndex="eia005" width="200" />  
  <odin:gridColumn  header="值" dataIndex="eia008" width="100" isLast="true"/>
</odin:gridColumnModel>

<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		
</odin:grid>

<odin:grid property="list" applyTo="gridDiv_grid3" title="个人缴费工资和个人账户明细" forceNoScroll="true" width="775" height="340">
<odin:gridDataModel>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name="" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="单位编号" width="100" dataIndex="" />
  <odin:gridColumn  header="单位名称" width="200" dataIndex="" />
   <odin:gridColumn  header="年份" width="50" dataIndex="" />
  <odin:gridColumn  header="月数" width="50" dataIndex="" />
  <odin:gridColumn  header="缴费基数" width="100" dataIndex="" />
  <odin:gridColumn  header="省平工资" width="100" dataIndex="" />
  <odin:gridColumn  header="指数" width="100" dataIndex="" />
  <odin:gridColumn  header="本年末个人账户累计" dataIndex="" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>










</odin:form>

<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>

