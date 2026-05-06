//为低保人员信息修改公用js



/**
 * 计算孤儿和重度残疾的城镇人员
 */
function getTownPerson(){
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc097_c=0
	    var hkc179_c=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("hkc305")==null||data.itemAt(i).get("hkc305")!=true){//判断人员是否为注销人员
		    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc097_c=hkc097_c+1;
		    		}
		    	}
		    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc179_c=hkc179_c+1;
		    		}
		    	}
	    	}
		} 
		document.all.hkc097_c.value=hkc097_c;
		document.all.hkc179_c.value=hkc179_c;
}

function changeHkc013(){
	var hkc013=document.all.hkc013.value;
	if(hkc013!=null&&hkc013=="3"){//为混合家庭
		//document.getElementById("div_table").style.display="";
		document.getElementById("div_table2").style.display="";
		document.getElementById("hkc098SpanId").style.display="none";
		document.getElementsByName("hkc098")[0].style.display="none";
	}else{
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("hkc098SpanId").style.display="";
		document.getElementsByName("hkc098")[0].style.display="";
	}
	calHome();
}

//复选框值处理
function checkHKC020(){
	var hkc020_1=document.all.hkc020_1.checked;
	var hkc020_2=document.all.hkc020_2.checked;
	var hkc020_3=document.all.hkc020_3.checked;
	var hkc020_4=document.all.hkc020_4.checked;
	var hkc020_5=document.all.hkc020_5.checked;
	var hkc020="";
	if(hkc020_1){
		hkc020="1";
	}
	if(hkc020_2){
		hkc020=hkc020+"2";
	}
	if(hkc020_3){
		hkc020=hkc020+"3";
	}
	if(hkc020_4){
		hkc020=hkc020+"4";
	}
	if(hkc020_5){
		hkc020=hkc020+"5";
	}
	//alert(hkc020.length);
	document.all.hkc020.value=hkc020;
}

/**
 * 计算家庭收入合计
 */
function calHome(){
	var hkc038=document.all.hkc038.value;//粮食类
	var hkc039=document.all.hkc039.value;//蔬 菜 类
	var hkc040=document.all.hkc040.value;//林 果 类
	var hkc044=document.all.hkc044.value;//养猪、禽类
    var hkc042=document.all.hkc042.value;//水产养殖类
    var hkc046=document.all.hkc046.value;//其他养殖业
	var hkc041=document.all.hkc041.value;//其它类收入
	var hkc043=document.all.hkc043.value;//劳动力固定性收入
	var hkc045=document.all.hkc045.value;//劳动力临时收入
	var hkc047=document.all.hkc047.value;//经营性收入
	var hkc048=document.all.hkc048.value;//财产性收入
	var hkc049=document.all.hkc049.value;//转移性收入
	var hkc186=document.all.hkc186.value;//赡养、抚养、扶养收入
	var hkc093=0;
	if(hkc038!=null&&hkc038!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc038);
	}
	if(hkc039!=null&&hkc039!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc039);
	}
	if(hkc040!=null&&hkc040!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc040);
	}
	if(hkc044!=null&&hkc044!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc044);
	}
	if(hkc042!=null&&hkc042!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc042);
	}
	if(hkc046!=null&&hkc046!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc046);
	}
	if(hkc041!=null&&hkc041!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc041);
	}
	if(hkc043!=null&&hkc043!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc043);
	}
	if(hkc045!=null&&hkc045!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc045);
	}
	if(hkc047!=null&&hkc047!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc047);
	}
	if(hkc048!=null&&hkc048!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc048);
	}
	if(hkc049!=null&&hkc049!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc049);
	}
	if(hkc186!=null&&hkc186!=""){
		hkc093=parseInt(hkc093)+parseInt(hkc186);
	}
	document.all.hkc093.value=hkc093;
	//alert(document.all.hkc176.value);
	if(document.all.hkc176.value!="0"){
		var hkc094=hkc093/parseInt(document.all.hkc176.value);
		document.all.hkc094.value=hkc094.toFixed(2);//年人均收入
		document.all.hkc095.value=(hkc094/parseInt(document.all.hkc090.value)).toFixed(2);//月人均收入
	}else{
		document.all.hkc094.value=0;//年人均收入
		document.all.hkc095.value=0;//月人均收入
	}
	
	clcHKC096();
	
}


function clcHKC096(){
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc176=document.all.hkc176.value;//享受待遇人数
	var hkc179=document.all.hkc179.value;//其中孤儿数
	var hkc180=document.all.hkc180.value;//其中城镇人数
	var hkc181=document.all.hkc181.value;//其中农村人数
	var hkc097=document.all.hkc097.value;//其中重度残疾人数
	var hkc098=document.all.hkc098.value;//低保标准
	var hkc095=document.all.hkc095.value;//低保月人均收入
	var hkc182=document.all.hkc182.value;//城镇低保标准
	var hkc183=document.all.hkc183.value;//农村低保标准
	var hkc179_c=document.all.hkc179_c.value;//城镇孤儿人数
	var hkc097_c=document.all.hkc097_c.value;//城镇重度残疾人数
	var hkc096=0;//家庭应发金额
	var bcje=0;//补差金额
	
	if(hkc009==null||hkc009==""){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc176==null||hkc176==""||hkc176=="0"){
		document.all.hkc096.value=0;
		return;
	}
	if(hkc095==null||hkc095==""||hkc095=="0"){
		document.all.hkc096.value=0;
		return;
	}
	
	/**
	 * 低保待遇算法，（低保待遇标准-月人均收入）*（待遇享受人数-孤儿数-重度残疾人数）+孤儿数*60+重度参数人数*低保待遇标准
	 * 如果家庭户口选择为 混合家庭，则其中的低保标准参考人员的户口性质获取
	 */
	 if(hkc013!=null&&hkc013=="3"){//为混合家庭
	 	if(parseInt(hkc180)>0){//表示存在城镇人员
	 		bcje=parseFloat(hkc182)-parseFloat(hkc095);//获取城镇补差金额
	 		if(bcje<60){//补差金额不到60的补足到60
	 			bcje=60;
	 		}
	 		hkc096=bcje*(parseFloat(hkc180)-parseFloat(hkc179_c)-parseFloat(hkc097_c))
	 		        +parseFloat(hkc179_c)*60
	 		        +parseFloat(hkc097_c)*parseFloat(hkc182);
	 	}
	 	if(parseInt(hkc181)>0){//表示存在农村人员
	 		bcje=parseFloat(hkc183)-parseFloat(hkc095);//获取农村补差金额
	 		if(parseFloat(bcje)<parseFloat(60)){//补差金额不到60的补足到60
	 			bcje=60;
	 		}
	 		hkc096=hkc096+bcje*(parseFloat(hkc181)-parseFloat(hkc179)+parseFloat(hkc179_c)-parseFloat(hkc097)+parseFloat(hkc097_c))
	 		        +(parseFloat(hkc179)-parseFloat(hkc179_c))*60
	 		        +(parseFloat(hkc097)-parseFloat(hkc097_c))*parseFloat(hkc183);
	 	}
	 }else{
	 	
	 	bcje=parseFloat(hkc098)-parseFloat(hkc095);//获取补差金额
	 	//alert(bcje);
 		if(bcje<60){//补差金额不到60的补足到60
 			bcje=60;
 		}
	 	hkc096=bcje*(parseFloat(hkc176)-parseFloat(hkc179)-parseFloat(hkc097))
	 	       +parseFloat(hkc179)*60
	 	       +parseFloat(hkc097)*parseFloat(hkc098);
	 }
	 if(hkc096<0){
	 	hkc096=0;
	 }
	 document.all.hkc096.value=hkc096.toFixed(2);
	 changeHkc018();
}


 function onclickhkc305(){
   		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc014=0;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    var hkc097_n=0;
	    for(var i=0;i<count;i++){
	    	//alert(data.itemAt(i).get("hkc305"));
	    	if(data.itemAt(i).get("hkc305")==null||data.itemAt(i).get("hkc305")!=true){//判断人员不是注销人员
	    	    hkc014=hkc014+1;
		    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc097_c=hkc097_c+1;
		    		}
		    		hkc097=hkc097+1;
		    	}
		    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc179_c=hkc179_c+1;
		    		}
		    		hkc179=hkc179+1;
		    	}
		    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
		    		hkc176=hkc176+1;
		    		//alert(data.itemAt(i).get("hkc073"));
		    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
		    			hkc181=hkc181+1;
		    		}else{
		    			hkc180=hkc180+1;
		    		}
		    		
		    	}
	    	}
	    }
	    document.all.hkc097.value=hkc097;
	    document.all.hkc179.value=hkc179;
	    document.all.hkc180.value=hkc180;
	    document.all.hkc181.value=hkc181;
	    document.all.hkc176.value=hkc176;
	    document.all.hkc097_c.value=hkc097_c;
	    document.all.hkc179_c.value=hkc179_c;
	    document.all.hkc014.value=hkc014;
	    calHome();
   }
   
   /**
    * 修改人员信息并计算其修改后可能变化的待遇
    */
   function aftereditgird(e){
   	    //alert("12121");
   		change(e);
   		var hkc097=0;
		var grid=Ext.getCmp('gridItem').store;
	    var data=grid.data;
	    var count = data.length;
	    var hkc014=0;
	    var hkc179=0;
	    var hkc180=0;
	    var hkc181=0;
	    var hkc176=0;
	    var hkc097_c=0
	    var hkc179_c=0;
	    var hkc097_n=0;
	    for(var i=0;i<count;i++){
	    	if(data.itemAt(i).get("hkc305")==null||data.itemAt(i).get("hkc305")!=true){//判断人员不是注销人员
	    	    hkc014=hkc014+1;
		    	if(data.itemAt(i).get("hkc028")=="6"){//判断是否为重度残疾
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc097_c=hkc097_c+1;
		    		}
		    		hkc097=hkc097+1;
		    	}
		    	if(data.itemAt(i).get("hkc029")=="13"){//判断是否为孤儿
		    		if(data.itemAt(i).get("hkc073")=="2"){//为城镇人员
		    			hkc179_c=hkc179_c+1;
		    		}
		    		hkc179=hkc179+1;
		    	}
		    	if(data.itemAt(i).get("hkc023")=="1"){//为家庭人员
		    		hkc176=hkc176+1;
		    		//alert(data.itemAt(i).get("hkc073"));
		    		if(data.itemAt(i).get("hkc073")=="1"){//为农村人员
		    			hkc181=hkc181+1;
		    		}else{
		    			hkc180=hkc180+1;
		    		}
		    		
		    	}
	    	}
	    }
	    document.all.hkc097.value=hkc097;
	    document.all.hkc097_n.value=parseInt(hkc097)-parseInt(hkc097_c);
	    document.all.hkc179.value=hkc179;
	    document.all.hkc180.value=hkc180;
	    document.all.hkc181.value=hkc181;
	    document.all.hkc176.value=hkc176;
	    document.all.hkc097_c.value=hkc097_c;
	    document.all.hkc179_c.value=hkc179_c;
	    document.all.hkc014.value=hkc014;
	    calHome();
   }
   /**
    * 计算人均面积
    */
   function changeHkc018(){
	var hkc018=document.all.hkc018.value;
	if(hkc018=="" || hkc018==0){
		
	}else{
		var hkc014=document.all.hkc014.value;
		if(hkc014==""||hkc014==0){
			
		}else{
			document.all.hkc019.value=(hkc018/hkc014).toFixed(2);;
		}
		
	}
	
}

