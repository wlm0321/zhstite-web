<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/insurereg/getErz001Stub.js"></script>
<script type="text/javascript" src="BenefitConfirm2.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchByNameStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/ruralmgmt/benefitconfirm/SaveAction.do?method=save" method="post">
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
			   	 <odin:dateEdit property="aic162" label="退休时间" required="true" onchange="aic162Change(this)"/>
			   </tr>
				<tr> 
		    		
		    		<odin:dateEdit property="eae007" label="待遇开始年月" format="Ym" required="true" readonly="false" onchange="eae007Change()" />
		   			<odin:textEdit property="enc110" label="老农保编号" readonly="true" />
		   			
		   			<td></td>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>		
	<td>
	   <odin:groupBox title="待遇核定" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<odin:numberEdit property="eic009" label="退休工资" readonly="true" decimalPrecision="1" />
		    		<odin:numberEdit property="eac062" label="补发月数" readonly="true" />
					<odin:numberEdit property="eac063" label="补发金额" readonly="true" />
		   		<tr>
		   			<odin:textEdit property="aae013" label="备注" />
		   			<odin:textEdit property="eae007s" label="居保待遇开始"  value="0"/>
		   			<odin:numberEdit property="eac0632" label="原补发金额" readonly="true" />
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>	   
</tr>
<tr>
	<td>
		<odin:groupBox title="录入标志 ">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
			   <tr>
			   		<odin:textEdit property="erz002" label="档案编号" size="100"></odin:textEdit>
			   		<!--<odin:textEdit property="erz003" label="入录时间(如:20170701)"></odin:textEdit>
			   		<odin:select property="erz001" label="类型" codeType="ERZ001" ></odin:select>
			   --></tr>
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter="aaa102 in('11')" onchange="aae145Change"/>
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
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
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

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aac006"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="eac001"/>

<odin:hidden property="flag"/>
</table>

<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	

<odin:editgrid property="list" applyTo="grid1" counting="true" grouping="true" groupCol="hz" title="缴费信息" width="785" height="300" autoFill="false">
	<odin:gridDataModel>
  		<odin:gridDataCol name="hz" /> 
  		<odin:gridDataCol name="aae058" />
  		<odin:gridDataCol name="eae046" />   
  		<odin:gridDataCol name="eac046" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
  		<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  		<odin:gridColumn  header="缴费金额" dataIndex="aae058" width="150"/>
  		<odin:gridColumn  header="缴费日期" dataIndex="eae046" width="250"/>
  		<odin:gridColumn  header="核定金额" dataIndex="eac046" width="150" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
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

