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
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="人员基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="a1" label="社保编码"  required="true"/>  
			     <odin:textIconEdit  property="a5_" label="单位编号"  size="25" required="true"/>  
				 <odin:textEdit property="a6_" size="43" disabled="true"/> 			     
			   </tr>			   
			   <tr>
			     <odin:dateEdit property="a4" label="出生日期" disabled="true"/>
			     <odin:textIconEdit  property="a5" label="证件号码"  size="25" disabled="true"/>  
				 <odin:textEdit property="a6" size="43" disabled="true"/> 
			   </tr>
			   <tr>
				 <odin:textEdit property="a2" label="姓名"  disabled="true"/>
				 <odin:select property="a3" label="性别" data="['0', '男'],['1', '女']" disabled="true" width="144"/>			   
			     <odin:dateEdit property="a7" label="参加工作日期" disabled="true" width="144"/>  
			   </tr>	
			   <tr>
				 <odin:select property="a8" label="民族" data="['01', '汉族'],['02', '蒙古族'],['03', '回族'],['04', '藏族']" width="144" disabled="true" />
				 <odin:select property="a9" label="文化程度" disabled="true" data="['11', '博士'],['12', '硕士'],['21', '大学'],['31', '大专']" width="144"/> 			   
			     <odin:select property="a10" label="乡镇街道" data="['1', '廿三里街道'],['2', '宾王路']" disabled="true" width="144"/>  
			   </tr>
			   <tr>
				 <odin:select property="a11" label="社区或村" data="['1', '新华社区'],['2', '义乌赤塘新村']" disabled="true" width="144"/>
				 <odin:select property="a12" label="登记原因" data="['0001', '职工新增'],['0002', '职工异地转入'],['0003', '供养新增'],['0004', '土保新增']" disabled="true" width="144"/> 			   
			     <odin:select property="a13" label="户口性质" data="['1', '本市非农户口'],['2', '本市农业户口'],['3', '本省非农户口']" disabled="true" width="144"/>  
			   </tr>	
			   <tr>
				 <odin:textEdit property="a14" label="户口所在地"  disabled="true"/>
				 <odin:select property="a15" label="用工性质" disabled="true" data="['1', '原固定职工'],['2', '城镇合同制职工'],['3', '农民合同制工人'],['4', '临时工']" width="144"/> 			   
			     <odin:select property="a16" label="个人身份"  disabled="true" data="['1', '工人'],['11', '老农保']" width="144"/>  
			   </tr>
			   <tr>
				 <odin:select property="a17" label="行政职务" disabled="true" data="['030', '部长级'],['033', '相当部长级']" width="144"/>
				 <odin:select property="a18" label="工人技术等级" data="['1', '初级工'],['2', '中级工']" disabled="true" width="144"/> 			   
			     <odin:select property="a19" label="专业技术职务" data="['1', '正高级技术职务'],['2', '副高级技术职务']" width="144" disabled="true"/>  
			   </tr>
			   <tr>
				 <odin:textEdit property="a20" label="联系电话" disabled="true"/>
				 <odin:textEdit property="a21" label="手机" disabled="true"/> 			   
			   </tr>	   		   
			</table>
		</odin:groupBox>	
		<odin:groupBox title="基本账户调整">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			  <odin:tabLayOut />
              <tr>
              <odin:textEdit property="a22" label="历年账户" required="true"/>
              <odin:textEdit property="a23" label="本年账户" required="true"/>
              </tr>
              <tr>
                  <odin:textEdit property="a26" label="备注" colspan="4" size="" />
              </tr>         
              </table>
		</odin:groupBox>
		<odin:groupBox title="公务员补助账户调整">
			<table border="0" id="myform3" align="center" width="100%"  cellpadding="0" cellspacing="0">
			  <odin:tabLayOut />
              <tr>
              <odin:textEdit property="a24" label="历年账户" required="true"/>
              <odin:textEdit property="a25" label="本年账户" required="true"/>
              </tr>
              <tr>
                  <odin:textEdit property="a26" label="备注" colspan="4" size="" />
              </tr>              
              </table>
		</odin:groupBox>		  
	   </td>
    </tr>
</table>
<table border="0" id="myform4" align="center" width="765"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="520"></td>
    <td width="60" ><odin:button text="&nbsp打印&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp计算利息&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp操作日志&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

