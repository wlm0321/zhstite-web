<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>   
			 <odin:textIconEdit property="eac012" label="医疗机构" required="true" size="12"/>			 
			 <odin:select property="AKA130" label="报销类型" disabled="true" data="" size="12" required="true"/>
			 <td>
				<table>
					<tr>			       
					    <odin:textEdit property="AAE002B" label="费用时间段" size="9" required="true"/>
					    <td nowrap>---</td>
					    <odin:textEdit property="AAE002E" size="9"/>
					 </tr>			
				</table>
			</td>
			<td align="left"><odin:button text="查询" handler ="doSave" /></td>
		   </tr>      				 
		</table>
	</odin:groupBox>  
   </td>
</tr>	
</table>
		
		<odin:grid sm="checkbox" property="grid" width="775" height="160" autoFill="false" title="报销费用信息">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="AAE030" />
		  <odin:gridDataCol name="AAE031" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="AKA060" />
		  <odin:gridDataCol name="AKA061" />
		  <odin:gridDataCol name="AKA069" />
		  <odin:gridDataCol name="AKA06" />
		  <odin:gridDataCol name="AKA063" />
		  <odin:gridDataCol name="AAE031" type="float"/>
		  <odin:gridDataCol name="EKA034" type="float"/>
		  <odin:gridDataCol name="AKA060" type="float"/>
		  <odin:gridDataCol name="AKA061" type="float"/>
		  <odin:gridDataCol name="AKA069" type="float"/>
		  <odin:gridDataCol name="AKA06" />
		  <odin:gridDataCol name="AKA063" />
		  <odin:gridDataCol name="AKA061" />
		  <odin:gridDataCol name="AKA069" />
		  <odin:gridDataCol name="AKA06" />
		  <odin:gridDataCol name="AKA063" type="float"/>	
		  <odin:gridDataCol name="ead026" isLast="true" />
		</odin:gridDataModel>
		<odin:gridColumnModel>
		<odin:gridSmColumn />
		  <odin:gridColumn  id="yes" header="社保编号" dataIndex="AAE030" width="100"/>
		  <odin:gridColumn  header="姓名" dataIndex="AAE031" width="100"/>
		  <odin:gridColumn  header="医疗人员类型" dataIndex="EKA034" width="100"/>
		  <odin:gridColumn  header="医院" dataIndex="AKA060" width="100"/>
		  <odin:gridColumn  header="就诊号" dataIndex="AKA061" width="100"/>
		  <odin:gridColumn  header="科室" dataIndex="AKA069" width="100"/>
		  <odin:gridColumn  header="疾病" dataIndex="AKA06" width="100"/>
		  <odin:gridColumn  header="就诊开始时间" dataIndex="AKA063" width="100"/>
		  <odin:gridColumn  header="就诊结束时间" dataIndex="AAE031" width="100"/>
		  <odin:gridColumn  header="总费用" dataIndex="EKA034" width="100"/>
		  <odin:gridColumn  header="乙类自负" dataIndex="AKA060" width="100"/>
		  <odin:gridColumn  header="自费费用" dataIndex="AKA061" width="100"/>
		  <odin:gridColumn  header="可报费用" dataIndex="AKA069" width="100"/>
		  <odin:gridColumn  header="起伏线" dataIndex="AKA06" width="100"/>
		  <odin:gridColumn  header="统筹支付" dataIndex="AKA063" width="100"/>
		  <odin:gridColumn  header="大病支付" dataIndex="AKA061" width="100"/>
		  <odin:gridColumn  header="补助支付" dataIndex="AKA069" width="100"/>
		  <odin:gridColumn  header="劳模支付" dataIndex="AKA06" width="100"/>
		  <odin:gridColumn  header="卡付金额" dataIndex="AKA063" width="100"/>
		  <odin:gridColumn  header="现金支付" dataIndex="ead026" isLast="true" width="100"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['001','','','','',,,,,,,,,]
		</odin:griddata>		
		</odin:grid>

		<odin:editgrid property="grid2" width="775" height="160" autoFill="false" title="费用明细">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="EKD007" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="AKA061" />   
		  <odin:gridDataCol name="AKA074"/>
		  <odin:gridDataCol name="AKA067" />
		  <odin:gridDataCol name="AKC225" type="float"/>
		  <odin:gridDataCol name="AKC226" type="float" />
		  <odin:gridDataCol name="AKC227" type="float" />
		  <odin:gridDataCol name="AKA069" type="float" />
		  <odin:gridDataCol name="EKC109" type="float" />
		  <odin:gridDataCol name="AKC228" type="float" />
		  <odin:gridDataCol name="EKC058" type="float" />
		  <odin:gridDataCol name="EKC126" type="float" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn  id="yfes" header="明细序号"  dataIndex="EKD007" width="60"/>
		  <odin:gridColumn  header="目录类别" dataIndex="EKA034" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="EKA034" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="AKA061" width="60"/>
		  <odin:gridColumn  header="医嘱日期"  dataIndex="AKA074" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="AKA067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="AKC225" width="40"/>
		  <odin:gridEditColumn  header="数量"  dataIndex="AKC226" editor="number" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="AKC227" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="AKA069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="EKC109" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="AKC228" width="60"/>
		  <odin:gridColumn  header="扣除数量"  dataIndex="EKC058" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="EKC126" editor="number" width="60" isLast="true"/>		  
		</odin:gridColumnModel>
		<odin:griddata>
		        ['001','','','','',,,,,,,,]
		</odin:griddata>		
		</odin:editgrid>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"><odin:button text="操作日志" handler ="doSave" /></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="审核通过" handler ="doSave" /></td>   
    <td width="40"><odin:button text="审核不通过" handler ="doSave" /></td>
    <td width="40"><odin:button text="读卡" handler ="doSave" /></td>
    <td width="40"><odin:button text="打印" handler ="doSave" /></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

