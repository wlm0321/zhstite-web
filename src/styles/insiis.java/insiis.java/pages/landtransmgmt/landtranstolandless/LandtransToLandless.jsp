<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土地流转转被征地</title>
<odin:head/>

<script type="text/javascript" src="LandtransToLandless.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtranstolandless/SaveAction.do?method=save" method="post">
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

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="eac070"/><!-- 人员状态 -->

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr>
     			<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
  	 		</tr>
   			<tr> 
      			<odin:select property="eac060" label="变动原因" required="true" codeType="eac060" filter="aaa105='7005'"></odin:select>
	  			<odin:dateEdit property="eac061" label="变动年月" format="Ym" required="true" onchange="eac061Change()" readonly="true"/> 
   				<odin:select property="aaz289" label="缴费档次" required="true" codeType="aaz289" filter="aaa105='13'"/>
   			</tr>
   			<tr>
      			<odin:textEdit property="aae013" label="备注" colspan="4" width="420"/>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform5" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="eac046" label="个人帐户储存额" readonly="true" decimalPrecision="2" />
	  			<odin:numberEdit property="aae019" label="本金" decimalPrecision="2" readonly="true"  />	 
	  			<odin:numberEdit property="aae239" label="利息" decimalPrecision="2" readonly="true"  />
   			</tr>
   			<tr> 
      			<odin:numberEdit property="ezz003" label="退还金额" readonly="true" decimalPrecision="2" />
	  			<td></td><td></td>
	  			<td></td><td></td>
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>		   
		<odin:groupBox title="支付方式信息" >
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
<tr>
	<td>
		<odin:groupBox title="退休信息">
			<table id="aaaa" style="display: none;" border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
   				<tr>  
   					<odin:dateEdit property="aic162" label="退休时间" readonly="true" size="23"/>
		    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" size="23"/>
		   			<odin:numberEdit property="aic165" label="退休个人账户总额" readonly="true" decimalPrecision="2" size="23"/>
   				</tr>
			</table>
			<table id="bbbb" style="display: none;" width="100%">
				<tr>
					<td width="375" align="left" valign="top">
						<div id="grid1"></div>
					</td>			
					<td align="left" valign="top">
						<div id="grid2"></div>
					</td>
				</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<odin:editgrid property="list" applyTo="grid1" title="城乡居民养老待遇" height="150" width="375" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
			<odin:gridDataCol name="aaa037"/>
			<odin:gridDataCol name="aae019" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
			<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
			<odin:gridColumn header="待遇项目名称" width="150" dataIndex="aaa037" />
			<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list1" applyTo="grid2" title="土地流转待遇" height="150" width="375" sm="row" >
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
			<odin:gridColumn header="待遇项目名称" width="150" dataIndex="aaa037" />
			<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" isLast="true" />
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

