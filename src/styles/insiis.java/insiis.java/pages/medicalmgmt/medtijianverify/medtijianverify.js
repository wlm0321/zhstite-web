
	function query(){
		if(document.all.eke054.value==""){
		   alert("年份不能为空！");
	  	   return false;   
		}
		if(document.all.eaz002.value==""){
  	       alert("审核状态不能为空！");
  	       return false;   
	  	}
	  	if(document.all.eaz002.value=="1"||document.all.eaz002.value=="2"){
  	       document.all.shtg.disabled=true;
  	       document.all.shbtg.disabled=true;
	  	}else{
  	       document.all.shtg.disabled=false;
  	       document.all.shbtg.disabled=false;
	  	}
  		var eke054 = document.all.eke054.value;
 		var eke084=document.all.eke084.value;
  		var eaz002 = document.all.eaz002.value;
  		var aac001 = document.all.aac001.value;
  		var akc021 = document.all.akc021.value;
  		var aae015beg = document.all.aae015beg.value.replace(/-/g,"");
  		var aae015end = document.all.aae015end.value.replace(/-/g,"");
  		var eaz051 = document.all.eaz051.value;
		retiredQuery(eke054,eke084,eaz002,aac001,akc021,aae015beg,aae015end,eaz051,queryExpMasterSuccess,failfun,null,null); 			
  	}
  	
	function queryExpMasterSuccess(response){
		 var sum = 0;
   		 var summ = 0;
    	var count = 0;
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.eac001=(response.data[i])[0];
  			grid1Data[i].data.aac003=(response.data[i])[1];
  			grid1Data[i].data.aab004=(response.data[i])[2];
  			grid1Data[i].data.akc021=(response.data[i])[3];
  			grid1Data[i].data.eke083=(response.data[i])[4];
  			grid1Data[i].data.eke084=(response.data[i])[5];	
  			grid1Data[i].data.aaz308=(response.data[i])[6];
  			grid1Data[i].data.aac001=(response.data[i])[7];
  			grid1Data[i].data.aaz159=(response.data[i])[8];
  			grid1Data[i].data.aaz002=(response.data[i])[9];
  			grid1Data[i].data.aae015=(response.data[i])[10];
    		grid1Data[i].data.aae016=(response.data[i])[11];
    		if(document.all.eaz051.value=='1'){
				grid1Data[i].data.eaz051='1';
			}else{
				grid1Data[i].data.eaz051='2';
			}
			var aae008=(response.data[i])[12];
			if(aae008=='1000'){
				grid1Data[i].data.aae008='工商银行';
			}else if(aae008=='2000'){
				grid1Data[i].data.aae008='秀洲农业银行';
			}else if(aae008=='3000'){
				grid1Data[i].data.aae008='建设银行';
			}else if(aae008=='2020'){
				grid1Data[i].data.aae008='市农业银行';
			}else if(aae008=='9100'){
				grid1Data[i].data.aae008='招商银行';
			}else if(aae008=='2010'){
				grid1Data[i].data.aae008='农行中山支行';
			}else if(aae008=='4000'){
				grid1Data[i].data.aae008='中国银行';
			}else if(aae008=='5000'){
				grid1Data[i].data.aae008='禾城合作银行';
			}else if(aae008=='6000'){
				grid1Data[i].data.aae008='邮政储蓄';
			}else if(aae008=='7000'){
				grid1Data[i].data.aae008='嘉兴银行';
			}else if(aae008=='8000'){
				grid1Data[i].data.aae008='上海银行';
			}else if(aae008=='9000'){
				grid1Data[i].data.aae008='交通银行';
			}else if(aae008=='9200'){
				grid1Data[i].data.aae008='浦发银行';
			}
			grid1Data[i].data.aae009=(response.data[i])[13];
			if(grid1Data[i].data.aae009==""||grid1Data[i].data.aae009==null){
				grid1Data[i].data.aae009=(response.data[i])[15];
			}
			grid1Data[i].data.aae010=(response.data[i])[14];
			grid1Data[i].data.aae116=(response.data[i])[16];
  		 
 		sum = (response.data[i])[4];
		summ += sum;
		count = response.data.length;
  		}  
  		
  		document.all.sum.value = summ +" 元";
		document.all.count.value = count + " 人";			
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 	function doAae015end(obj){	 
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime<document.all.aae015beg.value.replace(/-/g,"")){
	odin.alert("开始时间不能大于结束时间！");
	obj.value="";
	return;
		
	}}
  	function failfun(){
  		alert("查询失败！");
  	}
  	function save(){
		document.all.flag.value=1;
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	   document.all.shtg.disabled=false;
	  	   return null;
	  	}else{
			odin.getGridJsonData("grid1");	 
            odin.submit(document.MedtijianverifyForm,doSuccess,fail);  
		   } 
		 document.all.shtg.disabled=true;
	}
	
	 function fail(response){
	 	odin.showErrorMessage(response);
	 }	
	function doSuccess(){
        alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();

  	}
  	
  	function update(){
  		document.all.flag.value=2;
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");	 
            odin.submit(document.MedtijianverifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("操作成功");
  		document.all.shbtg.disabled=false;
  		query();
  	}
   
   function	print1(){
   	
   	 
//		  odin.reportPrint("JX03030024","Q001","KSSJ "+document.all.eke054.value+" XZ 2 ZT 1 "   ); 
//		  odin.reportPrint("JX03030024","Q001","KSSJ "+document.all.eke054.value+" XZ   ZT   eaz002 "+document.all.eaz002.value+" aac001 "+document.all.aac001.value+" akc021 "+document.all.akc021.value+" aae015beg "+document.all.aae015beg.value+" aae015end "+document.all.aae015end.value); 
    	var eke054=document.all.eke054.value;
   	var eaz002=document.all.eaz002.value;
   	if(!eaz002){
   		eaz002='null';
   	}
   	var aac001=document.all.aac001.value;
   	if(!aac001){
   		aac001='null';
   	}
   	var akc021=document.all.akc021.value;
   	if(!akc021){
   		akc021='null';
   	}
   	var aae015beg=document.all.aae015beg.value.replace(/-/g,"");
   	if(!aae015beg){
   		aae015beg='null';
   	}
   	var aae015end=document.all.aae015end.value.replace(/-/g,"");
   	if(!aae015end){
   		aae015end='null';
   	}
   	odin.reportPrint("JX03030024","Q001","KSSJ "+eke054+" eaz002 "+eaz002+" aac001 "+aac001+" akc021 "+akc021+" aae015beg "+aae015beg+" aae015end "+aae015end); 

//  	var dd=5;
//  	var cc=" (汇总) ";
//  if (document.all.eke084.value.replace(/(^\s*)|(\s*$)/g, "").length<1)	{
//  	
//  }else{
//  if (document.all.eke084.value=='4'){
//  	cc="(局计财处下发)";
//  }else{
//  	cc="(从工资中下发)";
//  }
//  	 dd=document.all.eke084.value;
//  }
//  	if(document.all.eke084.value=='0'){
//  		
//  	}else{
//  		 odin.reportPrint("JX03030018","Q001","LX "+dd+" WB "+cc+" KSSJ  "+document.all.eke054.value );  
//  	}
  	} 

