<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="Deadinfo.js"></script>
<script type="text/javascript" src="finddeadpersonStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员信息</title>
<odin:head/>
</head>
<body>
<odin:base>

<table width="98%" align="center">
<tr>
    <td>
     <odin:groupBox title="终止信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr> 
		   		<odin:select property="eac044" label="终止类型" readonly="true" codeType="EAC044"  />
   			 	<odin:dateEdit property="aae042" label="终止年月" format="Ym" readonly="true" />
   			 	<odin:numberEdit property="eic008" label="专户应支付" readonly="true"/>
		   </tr>
		   <tr>		
		  		<odin:numberEdit property="eic005" label="帐户储存额" readonly="true"/>
		  		<odin:numberEdit property="eic006" label="帐户个人部分" readonly="true" />
		  		<odin:numberEdit property="eic007" label="帐户应支付" readonly="true"  />
		   </tr>
		   <tr>
		   		<odin:numberEdit property="aic249" label="丧葬费" readonly="true"  />	
		   		<odin:numberEdit property="aic250" label="抚恤金" readonly="true" />
		   		<odin:numberEdit property="eic015" label="扣发养老金" readonly="true" />		
		   </tr>
		    <tr>
		   		<odin:numberEdit property="aic251" label="年终补贴" readonly="true" />
		   </tr>
		   <tr>
		   		<odin:numberEdit property="eac046" label="支付总额" readonly="true" />	
		   		
	 			<odin:dateEdit property="eac157" format="Y-m-d" label="死亡时间"  />		
		   		
		   					
		    	<odin:textEdit property="aae013" label="备注" readonly="true"/>
		   </tr>
		   <tr>	   		
		   			<td></td><td></td>
		   						<td></td><td></td>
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145"  />
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>
		   		 		<table id="bbb"  cellpadding="0" cellspacing="0" width="100%">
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
		   		 		<table id="ccc"  cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" filter="aaa102 not in ('01')" size="23" />
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa"  cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<odin:textEdit property="aae005" label="领取人电话" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd"  cellpadding="0" cellspacing="0" width="100%">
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
  
















</table>



<script>
	Ext.onReady(function(){
	  
		finddeadInfo();
	});
</script>
</odin:base>
</body>
</html>

