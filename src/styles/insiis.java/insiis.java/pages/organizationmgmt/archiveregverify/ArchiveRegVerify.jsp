<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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

<table width="100%" >     
	<tr>
		<td>
			<div id="div_grid1"></div>
	    </td>
		<td margin="0" valign="top" align="left" width="100%">
			<table align="left" cellpadding="0" cellspacing="0" width="100%">
			    <tr>
			        <td margin="0" valign="top"  width="100%">
					<odin:groupBox title="单位基本信息">
						<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:textEdit property="a1" label="单位编号" disabled="true" size="10"/>  
							 <odin:textEdit property="a2" label="单位名称" colspan="4" disabled="true" size="53"/>
						   </tr>
						   <tr>
						     <odin:textEdit property="a3" label="邮政编码" size="10" disabled="true"/>  
							 <odin:textEdit property="a4" label="单位地址" colspan="4" size="53" disabled="true"/>
						   </tr>
						   <tr>
						     <odin:select property="a5" label="单位性质" data="['10', '企业'],['11', '乡镇企业'],['12', '原乡镇企业'],['20', '事业'],['21', '全额拨款事业单位']" disabled="true" size="10"/>  
							 <odin:select property="a6" label="经济类型" data="['100', '内资企业'],['110', '国有全资企业'],['120', '集体全资企业'],['130', '股份合作企业']" disabled="true" size="10"/>
							 <odin:textEdit property="a7" label="组织机构编码" disabled="true" size="10"/> 
						   </tr>	
						   <tr>
						     <odin:select property="a8" label="主管部门" data="['1', '市委办'],['2', '市委组织部'],['10', '市委老干部局'],['11', '市人大'],['12', '市政协']" disabled="true" size="10"/>  
							 <odin:select property="a9" label="隶属关系" data="['1', '中央'],['2', '省'],['3', '计划单列市'],['4', '市、地区']" disabled="true" size="10"/>
							 <odin:select property="a10" label="所属行业" disabled="true" data="['01', '农，林，牧，渔业'],['02', '采矿业'],['03', '制造业'],['4', '电力，燃气及水的生产和供应业']"  size="10"/> 
						   </tr>
						   <tr>
						     <odin:select property="a11" label="单位分管员" data="['1', '张三'],['2', '李四'],['3', '王五']" disabled="true" size="10"/>  
							 <odin:select property="a12" label="税务机构编码" data="['1', '地税']" disabled="true" size="10"/>
							 <odin:textEdit property="a13" label="税务代码" disabled="true" size="10"/> 
						   </tr>	
						   <tr>
						     <odin:textEdit property="a14" label="登记证号码"  disabled="true" size="10"/>  
							 <odin:dateEdit property="a15_" label="登记证发放期" disabled="true" size="10"/>
							 <odin:textEdit property="a16" label="登记机构" size="10" disabled="true"/> 
						   </tr>
						   <tr>
						     <odin:select property="a17" label="乡镇街道" data="['1', '廿三里街道'],['2', '宾王路']" disabled="true" size="10"/>  
							 <odin:select property="a18" label="社区或村" data="['1', '新华社区'],['2', '义乌赤塘新村']" disabled="true" size="10"/>
						   </tr>			   		   
						</table>
					</odin:groupBox>
					<odin:groupBox title="工商执照信息">
						<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:select property="a19" label="执照种类" data="['01', '企业法人营业执照'],['02', '中华人民共和国企业法人营业执照'],['03', '联合行医执照'],['04', '社会办医行医执照']" size="10" disabled="true"/>  
							 <odin:textEdit property="a20" label="执照号码" size="10" disabled="true"/>
							 <odin:dateEdit property="a21" label="发照日期" size="10" disabled="true"/> 
						   </tr>
						   <tr>
						     <odin:dateEdit property="a22" label="有效日期" size="10" disabled="true"/>  
						   </tr>			   		   
						</table>
					</odin:groupBox> 
					<odin:groupBox title="批准成立信息">
						<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:textEdit property="a23" label="批准单位" size="10" disabled="true"/>  
							 <odin:textEdit property="a24" label="批准文号" size="10" disabled="true"/>
							 <odin:dateEdit property="a25" label="批准日期" size="10" disabled="true"/> 
						   </tr>		   		   
						</table>
					</odin:groupBox> 
					<odin:groupBox title="法人信息">
						<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:textEdit property="a26" label="姓名"  disabled="true" size="18"/>  
							 <odin:textEdit property="a27" label="身份证" disabled="true" size="18"/>
							 <odin:textEdit property="a28" label="电话" disabled="true" size="10"/> 
						   </tr>
						   <tr>
							 <odin:textEdit property="a29" label="手机" disabled="true" size="18"/> 
						   </tr>			   		   
						</table>
					</odin:groupBox> 
					<odin:groupBox title="缴费单位专管员">
						<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:textEdit property="a30" label="姓名"  disabled="true" size="18"/>  
							 <odin:textEdit property="a31" label="专管员所在部门" disabled="true" size="18"/>
							 <odin:textEdit property="a32" label="电话" disabled="true" size="10"/> 
						   </tr>
						   <tr>
							 <odin:textEdit property="a33" label="手机" disabled="true" size="18"/> 
							 <odin:textEdit property="a34" label="邮箱" colspan="4" disabled="true" size="50"/> 
						   </tr>			   		   
						</table>
					</odin:groupBox>
					</td>	
				</tr>
				<tr>
				    <td>
						<table border="0" id="myform3" align="" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						    <td width="460"></td>
						    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp审核&nbsp" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
						   </tr>
						</table>	    
				    </td>
				</tr>				
			</table>		
	    </td>
	</tr>

</table> 
  
<odin:gridWithCheckBox property="grid1" title="单位信息" applyTo="div_grid1" width="160" height="600">
			<odin:gridDataModel>
			  <!--odin:gridDataCol name="checkflag" />   -->  
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <!--  odin:gridColumn  id="yes" header="审核" width="20" dataIndex="checkflag" />-->
			  <odin:gridColumn  header="单位编号" width="80" dataIndex="eac012" />
			  <odin:gridColumn  header="单位名称" width="80" dataIndex="aac003" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			        ['01002344','浙江工程有限公司'],
			        ['01002345','富春客旅有限公司'],
			        ['01002346','华丰天线厂'],
			        ['01002347','浙江化工有限公司'],
			        ['01000235','市华协金属物资公司'],
			        ['01002362','上海邮政包装用品厂'],
			        ['01002381','浙江凯普斯'],
			        ['01000242','华能活性炭厂'],
			        ['01000244','富力加油站']
			</odin:griddata>		
</odin:gridWithCheckBox>
</odin:base>
</body>
</html>

