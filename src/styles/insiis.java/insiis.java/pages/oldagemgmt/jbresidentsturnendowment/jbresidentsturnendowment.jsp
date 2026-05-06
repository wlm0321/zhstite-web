<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老转职工养老</title>
<odin:head/>

<script type="text/javascript" src="jbresidentsturnendowment.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="checkgetPersonInfoStub.js"></script>
<script type="text/javascript" src="calculateyearStub.js"></script>
<script type="text/javascript" src="ArePaymentInformationStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/jbbenefitonlinepay/cheakStateStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbresidentsturnendowment/SaveAction.do?method=save" method="post">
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
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="biaoji"/>
<odin:hidden property="eac001"/>



<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="折算原因" required="true" codeType="eac060" filter="aaa105='6003'" value="600391" ></odin:select>
	  			<odin:dateEdit property="eac061" label="折算年月" format="Ym" required="true" onchange="eac061Change()"/> 
   				<odin:textEdit property="aae013" label="备注"/>
   			</tr>
   			<!--  <tr>
   				<odin:numberEdit property="eic007" label="个人帐户应支付" readonly="true"  />
      			<odin:numberEdit property="eic007s" label="利息" readonly="true"  />
      			<odin:numberEdit property="eac046" label="支付总额" readonly="true"  />
   			</tr>
   			-->
			</table>
		</odin:groupBox> 
	</td>
</tr>
<tr>
	<td>
		<odin:groupBox title="账户信息">
			<table border="0" id="myform5" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="eic007" label="个人帐户" readonly="true" decimalPrecision="2" onchange="eic007Change()"/>
      			
	  			<odin:numberEdit property="eac048" label="补贴账户" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="eac046" label="支付总额" decimalPrecision="2"  readonly="true" />	
	  			
	  			
   			</tr>
   				<tr> 
      			<odin:numberEdit property="qtzf11" label="个人缴费账户可折算金额" decimalPrecision="2"  readonly="true" />
      			
	  			<odin:numberEdit property="qtzf12" label="财政补贴账户可折算金额" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="qtzf13" label="年限补贴账户可折算金额" decimalPrecision="2"  readonly="true" />	
	  			
	  			
   			</tr>
   			<tr> 
   			<odin:numberEdit property="qtzf" label="缴费年限补贴" decimalPrecision="2"  readonly="true" />	
		   		<odin:numberEdit property="qtzf1" label="可折算金额" decimalPrecision="2"  readonly="true" />
		   		<odin:numberEdit property="qtzf2" label="总余额" decimalPrecision="2"  readonly="true" />	
		   			
   			</tr>
   					<tr> 
      			<odin:numberEdit property="qtzf21" label="个人缴费账户余额" decimalPrecision="2"  readonly="true" />
      			
	  			<odin:numberEdit property="qtzf22" label="财政补贴账户余额" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="qtzf23" label="年限补贴账户余额" decimalPrecision="2"  readonly="true" />	
	  			
	  			
   			</tr>
   			<tr> 
   			<odin:numberEdit property="qtzf3" label="折算月基数" decimalPrecision="2"  readonly="true" />
   			<odin:numberEdit property="qtzf4" label="折算月数" readonly="true" />
   			<odin:numberEdit property="aae005" label="电话号码"  />
   			<odin:hidden property="cc"/>
					<odin:checkbox property="biaoji_s" label="是否补中断缴费记录"></odin:checkbox>	     		
   			</tr>
   			
			</table>
		</odin:groupBox> 
	</td>
</tr>

<tr>
	<td>
		<odin:groupBox title="可转成个人账户金额的信息">
			<table border="0" id="myform6" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="eic007t" label="可转个人缴费账户" decimalPrecision="2"  readonly="true" />
	  			<odin:numberEdit property="eic008t" label="可转财政补贴账户" decimalPrecision="2"  readonly="true" />	
	  			<odin:numberEdit property="eac027lt" label="可转年限补贴账户" decimalPrecision="2"  readonly="true" />	
   			</tr>
   			<tr> 
      			<odin:numberEdit property="qtzf31" label="总金额" decimalPrecision="2"  readonly="true" />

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
		   						<odin:select property="aae145" label="支付方式" data="['21','社保直接发放']" required="true" onchange="aae145Change"/>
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
		   						<odin:textEdit property="aae0052" label="领取人电话" />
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
				
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac009" codeType="AAC009"></odin:gridSelectColJs>
	<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="重新计算" handler="docalculate" tooltip="重新计算"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="增加" handler="add" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="删除" isLast="true" handler="del" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
	<odin:editgrid property="grid" title="参保人员参保档次"   isFirstLoadData="false" autoFill="false"  forceNoScroll="false" width="800" height="120"  beforeedit="filter" afteredit="aftereditor" >
		<odin:gridJsonDataModel>
			
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="eaa082"></odin:gridDataCol>
			<odin:gridDataCol name="eaa083"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aac009"></odin:gridDataCol>
			<odin:gridDataCol name="aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="aaz159"></odin:gridDataCol>
			<odin:gridDataCol name="aic020"></odin:gridDataCol>
			<odin:gridDataCol name="aae035"></odin:gridDataCol>
			<odin:gridDataCol name="aae180_upper" />
	 		<odin:gridDataCol name="aae180_lower" />
	 			<odin:gridDataCol name="aae140" />
	 				<odin:gridDataCol name="aab033" />
	 					<odin:gridDataCol name="eac066" />
	 						<odin:gridDataCol name="aac013" />
	 						<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="60" hidden="true"  ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="150" hidden="true" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"  hidden="true"  edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="50" editor="select" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" width="80" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac009"  header="户口性质" editor="select" codeType="AAC009" width="60"></odin:gridColumn>
			<odin:gridEditColumn dataIndex="eaa082" header="居保开始年月" hidden="true" edited="true" editor="number" width="100" maxLength="6"></odin:gridEditColumn>
			<odin:gridEditColumn dataIndex="eaa083" header="居保结束年月" hidden="true" edited="true" editor="number" width="100" maxLength="6"></odin:gridEditColumn>
			<odin:gridColumn dataIndex="aaz001" hidden="true" header="单位ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz157" hidden="true" header="人员保险明细ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz159" hidden="true" header="人员参保ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" hidden="true" header="险种类型" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab033" hidden="true" header="征收方式" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac066" hidden="true" header="参保身份" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac013" hidden="true" header="用工形式" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="ezd001" hidden="true" header="特殊标志" width="60"></odin:gridColumn>
			<odin:gridEditColumn  editorId="aaz289_filter"  dataIndex="aaz289" header="缴费档次" codeType="AAZ289" edited="true" width="130" editor="select"    ></odin:gridEditColumn>
			<odin:gridColumn   header="缴费基数" width="80" dataIndex="aic020" editor="number" edited="true" />
			<odin:gridColumn   header="所属年份" width="100" dataIndex="aae035" editor="number"  hidden="true" edited="true" />
			<odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true" hidden="true"/>
 	 		<odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>
<tr>
	<td>		   
				
	
	
	<odin:editgrid property="grid1" topBarId="myToolBar" title="参保人员折算职保缴费记录" isFirstLoadData="false" autoFill="false"  forceNoScroll="false" width="800" height="360"  beforeedit="filter" afteredit="aftereditor" >
		<odin:gridJsonDataModel>
			
		
			<odin:gridDataCol name="zsnx" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel >
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			
			
 	 		<odin:gridColumn   header="折算年限" width="120" dataIndex="zsnx"  editor="number" edited="true"   isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>
</table>

</odin:form>
<script>
	Ext.onReady(function(){	
		aae145Change();
	});
</script>
</odin:base>
</body>
</html>

