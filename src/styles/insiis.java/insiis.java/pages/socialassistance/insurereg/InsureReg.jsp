<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员增加</title>
<odin:head/>

<script type="text/javascript" src="InsureReg.js"></script>


<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="saveInfo" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	</br></br>
<tags:SysParam/>













<odin:groupBox title="人员增加" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>
		   			 		<tr>
	<odin:textEdit property="aae013" label="姓名" required="true"/>
	<odin:select property="eac0600" label="性别" required="true"  ></odin:select>
	<odin:numberEdit property="eic009" label="身份证" required="true"/>
		   					</tr>
		   					<tr>
	<odin:numberEdit property="eic009" label="社保编码" required="true"/>
	
	<odin:dateEdit property="eae007" label="待遇开始时间" format="Ym"  required="true"/>
	<odin:textEdit property="aae013" label="家庭住址"/>
	
		   						
		   						
		   					</tr>
		   						<tr>

	
	
	<odin:textEdit property="aae013" label="原单位"/>
	<odin:textEdit property="aae013" label="备注" width="200" colspan="6" />
		   						
		   						
		   					</tr>
		   					
		   					
		   				
		   				
		   				
		   					
		   					
		   		</table>
		   	 </td>
		 </tr>
		   	 
		 
		   	

		
		</odin:groupBox>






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












<odin:groupBox title="计算" >
			
	 <odin:tabLayOut/>
	 	<tr>
	 		 <td>
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>
		   			 		<tr>
	
	<odin:select property="eac06001" label="人员类别" required="true"  ></odin:select>

		   					</tr>
		   					<tr>
	<odin:numberEdit property="eic009" label="生活困难补助金" />

		   						
		   						
		   					</tr>
   					
		   		</table>
		   	 </td>
		 </tr>
		   	 
		 
		   	

		
		</odin:groupBox>





















</odin:base>
</body>
</html>

<tags:SysCalControl/>

