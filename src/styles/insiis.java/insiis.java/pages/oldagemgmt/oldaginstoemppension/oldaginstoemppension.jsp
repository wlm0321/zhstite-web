<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<% 
	Long aae002 = new SysCal().getOpym();
   	Double eaa022_d = new YearPolicyParaBS().getYearPolicyPara("46",aae002);
   	String eaa022 = eaa022_d.toString();
%>
<%@page import="com.insigma.siis.local.util.SysCal"%>
<%@page import="com.insigma.siis.local.business.common.bs.YearPolicyParaBS"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>老农保折算职工养老基金</title>
<odin:head/>
<script type="text/javascript" src="calculateDataStub.js"></script>
<script type="text/javascript" src="acn1infoStub.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="oldaginstoemppension.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="takeCalParamStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<script type="text/javascript" src="checkYLDYStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/ruralmgmt/oldaginstoemppension/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
 					<tags:BasicCorpInfoSimple  dispWidth="255" required="true" selectSuccess="doChange"/>
 					 
    				<odin:hidden property="eaa022" value="<%=eaa022 %>"/>
		   		</tr>
				<tr> 
					
				</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="终止信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:select property="eac060" label="终止原因" required="true" codeType="eac060" filter="aaa105='9003'" ></odin:select>				    
		    		<odin:dateEdit property="eac061" label="终止年月" format="Ym" required="true"/> 
		   			<odin:numberEdit property="eac046" label="支付总额" readonly="true" decimalPrecision="2" />
		   			<td></td><td></td>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="eac157" label="死亡时间"  />
		   			<odin:textEdit property="aae013" label="备注" />
		   		</tr>
		   		<tr>
		   			<odin:checkbox property="flag_zdbj" label="是否补缴中断缴费记录" onclick="reSetCal"></odin:checkbox>
		   			<odin:hidden property="flag1"></odin:hidden>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr> 
<tr>
	<td>		   
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021"  size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" onchange="aae136change()"/>
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<odin:textEdit property="aae005" label="领取人电话" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" />
		   						<odin:textEdit property="aae009" label="开户名" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		
		   	</table>
		</odin:groupBox>
	</td>
</tr>
<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid2"></div>
		</td>			
	</tr>
</table>
<odin:editgrid property="list2" applyTo="grid2" counting="true" grouping="true" groupCol="hz" title="计算过程" width="785" height="300" autoFill="false">
	<odin:gridDataModel>
  		<odin:gridDataCol name="hz" /> 
  		<odin:gridDataCol name="enc110" />   		
  		<odin:gridDataCol name="eae046" /> 
  		<odin:gridDataCol name="aae058" />
  		<odin:gridDataCol name="month" />   
  		<odin:gridDataCol name="pay" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
  		<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  		<odin:gridColumn  header="农保编号" dataIndex="enc110" width="200"/>		
  		<odin:gridColumn  header="缴费日期" dataIndex="eae046" width="150"/>
  		<odin:gridColumn  header="缴费金额" dataIndex="aae058" width="150"/>
  		<odin:gridColumn  header="总月数" dataIndex="month" width="80"/>
  		<odin:gridColumn  header="核定金额" dataIndex="pay" width="150" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]
    	}
	</odin:gridJsonData>		
</odin:editgrid>

	
  
  




<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>

<div  id = "div_grid1">
<odin:editgrid  property="grid1"  title="农保人员缴费信息" width="783" height="436"  >
	<odin:gridJsonDataModel>
		 <odin:gridDataCol name="enc110"/>
	    <odin:gridDataCol name="aae022"/>
 		<odin:gridDataCol name="aae024"/>	     
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae140"/>
        <odin:gridDataCol name="aaz001" />
        <odin:gridDataCol name="aab004"/>   
        <odin:gridDataCol name="eae045"/>  
	  	<odin:gridDataCol name="eae046" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="农保编号" dataIndex="enc110"  width="50" hidden="true" /> 
    	 <odin:gridColumn  header="个人应缴金额" dataIndex="aae022"  width="50"  hidden="true"/> 	
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024"  width="50" hidden="true"/>
	  	<odin:gridColumn  header="总金额" dataIndex="aae058"  width="50"  /> 	
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="50"/>
	    <odin:gridColumn  header="组织ID" width="60" dataIndex="aaz001" edited="false" hidden="true"/>
	    <odin:gridColumn  header="单位名称" width="60" dataIndex="aab004" edited="false" width="50" />
	  	<odin:gridColumn  header="管理费" dataIndex="eae045"  width="50" hidden="true" /> 	
	  	<odin:gridColumn  header="缴费日期" dataIndex="eae046"  width="50" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
</div> 
<odin:groupBoxNew contentEl="div_grid1" property="group_div_grid1" collapsible="true" ></odin:groupBoxNew>
 
 <odin:editgrid property="grid3" title="参保人员折算职保缴费记录" width="783" height="336" >
		<odin:gridJsonDataModel>
			
			<odin:gridDataCol name="zsnx"></odin:gridDataCol>
			<odin:gridDataCol name="zsje" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel >
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			
			<odin:gridColumn   header="折算年限" width="30" dataIndex="zsnx"  editor="text" edited="false"/>
 	 		<odin:gridColumn   header="折算金额" width="100" dataIndex="zsje"  editor="text" edited="false"   isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
 </odin:editgrid>
 
  


<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aac006"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="eac001"/>
<odin:hidden property="eac046S"/>
<odin:hidden property="eac046bak"/>
<odin:hidden property="saveData"/>
<odin:hidden property="gridData"/>
<odin:hidden property="enc110"/>

</table>

</odin:form>
</odin:base>
<script>
Ext.onReady(
	function(){
		Ext.getCmp('group_div_grid1').hide();
	}	
	
);
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

